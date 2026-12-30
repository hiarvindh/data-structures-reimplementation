import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic class.
 * This class declares all the methods necessary for the ArrayList class.
 */
public class ArrayList<E> extends AbstractList<E> implements List<E>, RandomAccess, Cloneable, Serializable
{
	// The 3 following variables will be used to manage this ArrayList.
	private int size;
	private int capacity;
	private E[] array;

	/**
	 * Constructs an empty list with an initial capacity of ten.
	 */
	@SuppressWarnings("unchecked")
	public ArrayList()
	{
		this.size = 0;
		this.capacity = 10;
		this.array = (E[]) new Object[capacity];
	}

	/**
	 * Constructs an empty list with the specified initial capacity.
	 * @param initialCapacity the capacity to initialize the array with
	 * @throw IllegalArgumentException if [initialCapacity] is less than or equal to 1
	 */
	@SuppressWarnings("unchecked")
	public ArrayList(int initialCapacity)
	{
		if(initialCapacity <= 1)
		{
			throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
		}
		this.size = 0;
		this.capacity = initialCapacity;
		this.array = (E[]) new Object[capacity];
	}

	/**
	 * Constructs a list containing the elements of the specified collection, in the order they are returned by the collection's iterator.
	 * @param c Collection of values to initialize this ArrayList with
	 * @throws IllegalArgumentException if the collection has less than or equal to 1 element
	 */
	@SuppressWarnings("unchecked")
	public ArrayList(Collection<? extends E> c)
	{
		if(c == null || c.contains(null))
		{
			throw new IllegalArgumentException("Illegal Collection: " + c);
		}
		if(c.isEmpty())
		{
			this.size = 0;
			this.capacity = 10;
			this.array = (E[]) new Object[capacity];
		}
		else if(c.size() == 1)
		{
			this.size = 1;
			this.capacity = 10;
			this.array = (E[]) new Object[capacity];
			this.array[0] = c.iterator().next();
		}
		else
		{
			this.size = 0;
			this.capacity = c.size() + c.size() / 2;
			this.array = (E[]) new Object[capacity];
			Iterator<? extends E> it = c.iterator();
			while(it.hasNext())
			{
				this.array[size++] = it.next();
			}
		}
	}

	/**
	 * Ensures that the array controlling this ArrayList has enough space.
	 */
	@SuppressWarnings("unchecked")
	private void ensureCapacity()
	{
		if(this.size == this.capacity)
		{
			int newCap = this.capacity + this.capacity / 2;
			E[] newArray = (E[]) new Object[newCap];
			System.arraycopy(this.array, 0, newArray, 0, this.size);
			this.capacity = newCap;
			this.array = newArray;
		}
	}

	/**
	 * Inserts the specified element at the specified position in this list.
	 * @param index the location at which to add a value
	 * @param element the value to be added to this ArrayList
	 * @throws IllegalArgumentException if the value is null or index is less than 0 or index is greater than or equal to the array's length
	 */
	@Override
	public void add(int index, E element)
	{
		if(element == null)
		{
			throw new IllegalArgumentException("Illegal Index: " + index);
		}
		if(index < 0 || index > size)
		{
			throw new IllegalArgumentException("Illegal Index: " + index);
		}
		ensureCapacity();
		if(index == this.size)
		{
			this.array[index] = element;
		}
		else
		{
			for(int i = this.size; i < index; i--)
			{
				this.array[i] = this.array[i - 1];
			}
			this.array[index] = element;
		}
		this.size++;
	}

	/**
	 * Appends the specified element to the end of this list.
	 * @param e the value to be added to this ArrayList
	 * @throws IllegalArgumentException if the value is null
	 */
	@Override
	public boolean add(E e)
	{
		if(e == null)
		{
			throw new IllegalArgumentException("Illegal Element: " + e);
		}
		ensureCapacity();
		this.array[this.size] = e;
		this.size++;
		return true;
	}

	/**
	 * Inserts all of the elements in the specified collection into this list, starting at the specified position.
	 * @param index the position at which to insert the first element
	 * @param c the elements to insert
	 * @return true if this list changed as a result of the call
	 * @throws IllegalArgumentException if the index is out of range or the collection is null
	 */
	@SuppressWarnings("unchecked")
	@Override
	public boolean addAll(int index, Collection<? extends E> c)
	{
		if(c == null || c.contains(null))
		{
			throw new IllegalArgumentException("Illegal Collection: " + c);
		}
		if(index < 0 || index > size)
		{
			throw new IllegalArgumentException("Illegal Index: " + index);
		}
		if(c.isEmpty())
		{
			return false;
		}
		if(index == this.size)
		{
			Iterator<? extends E> iterator = c.iterator();
			while(iterator.hasNext())
			{
				ensureCapacity();
				this.array[this.size] = iterator.next();
				this.size++;
			}
		}
		else
		{
			E[] values = (E[]) c.toArray();
			for(int i = values.length - 1; i >= 0; i--)
			{
				ensureCapacity();
				for(int j = this.size; j > index; j--)
				{
					this.array[j] = values[j - 1];
				}
				this.array[index] = values[i];
				this.size++;
			}
		}
		return true;
	}

	/**
	 * Appends all of the elements in the specified collection to the end of this list.
	 * @param c the elements to append
	 * @return true if this list changed as a result of the call
	 * @throws IllegalArgumentException if the collection is null
	 */
	@Override
	public boolean addAll(Collection<? extends E> c)
	{
		if(c == null || c.contains(null))
		{
			throw new IllegalArgumentException("Illegal Collection: " + c);
		}
		if(c.isEmpty())
		{
			return false;
		}
		Iterator<? extends E> iterator = c.iterator();
		while(iterator.hasNext())
		{
			ensureCapacity();
			this.array[this.size] = iterator.next();
			this.size++;
		}
		return true;
	}

	/**
	 * Adds an element as the first element of this list.
	 * @param element the element to add
	 * @throws IllegalArgumentException if the value is null
	 */
	@Override
	public void addFirst(E element)
	{
		if(element == null)
		{
			throw new IllegalArgumentException("Illegal Element: " + element);
		}
		ensureCapacity();
		for(int i = this.size; i > 0; i--)
		{
			this.array[i] = this.array[i - 1];
		}
		this.array[0] = element;
		this.size++;
	}

	/**
	 * Adds an element as the last element of this list.
	 * @param element the element to add
	 * @throws IllegalArgumentException if the value is null
	 */
	@Override
	public void addLast(E element)
	{
		if(element == null)
		{
			throw new IllegalArgumentException("Illegal Element: " + element);
		}
		ensureCapacity();
		this.array[this.size++] = element;
		this.size++;
	}

	/**
	 * Removes all of the elements from this list.
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void clear()
	{
		this.size = 0;
		this.capacity = 10;
		this.array = (E[]) new Object[capacity];
	}

	/**
	 * Returns a shallow copy of this ArrayList instance.
	 * @return a shallow copy of this list
	 */
	@Override
	public Object clone()
	{
		ArrayList<E> list = new ArrayList<>();
		for(int i = 0; i < this.size; i++)
		{
			list.add(this.array[i]);
		}
		return list;
	}

	/**
	 * Returns true if this list contains the specified element.
	 * @param o the element to search for
	 * @return true if the element is present
	 */
	@Override
	public boolean contains(Object o)
	{
		if(o == null)
		{
			return false;
		}
		int i = 0;
		while(i < this.size && !(this.array[i].equals(o)))
		{
			i++;
		}
		return i < this.size;
	}

	/**
	 * Compares the specified object with this list for equality.
	 * @param o the object to compare with this list
	 * @return true if the object is an equal list
	 */
	@Override
	public boolean equals(Object o)
	{
		if(this == o)
		{
			return true;
		}
		if(!(o instanceof ArrayList))
		{
			return false;
		}
		ArrayList<?> other = (ArrayList<?>) o;
		if(this.size != other.size)
		{
			return false;
		}
		for(int i = 0; i < this.size; i++)
		{
			if(!this.array[i].equals(other.array[i]))
			{
				return false;
			}
		}
		return true;
	}

	/**
	 * Performs the given action for each element until all elements have been processed or the action throws an exception.
	 * @param action the action to perform for each element
	 * @throws IllegalArgumentException if the action is null
	 */
	@Override
	public void forEach(Consumer<? super E> action)
	{
		if(action == null)
		{
			throw new IllegalArgumentException("Illegal Action: " + action);
		}
		for(int i = 0; i < this.size; i++)
		{
			action.accept(this.array[i]);
		}
	}

	/**
	 * Returns the element at the specified position in this list.
	 * @param index the position of the element to return
	 * @return the element at that position
	 * @throws IllegalArgumentException if index is less than 0 or greater than or equal to size()
	 */
	@Override
	public E get(int index)
	{
		if(index < 0 || index >= size)
		{
			throw new IllegalArgumentException("Illegal Index: " + index);
		}
		return this.array[index];
	}

	/**
	 * Gets the first element of this list.
	 * @return the first element
	 */
	@Override
	public E getFirst()
	{
		if(this.size == 0)
		{
			throw new NoSuchElementException("ArrayList empty");
		}
		return this.array[0];
	}

	/**
	 * Gets the last element of this list.
	 * @return the last element
	 */
	@Override
	public E getLast()
	{
		if(this.size == 0)
		{
			throw new NoSuchElementException("ArrayList empty");
		}
		return this.array[this.size - 1];
	}

	/**
	 * Returns the hash code value for this list.
	 * @return the hash code
	 */
	@Override
	public int hashCode()
	{
		int hash = 0;
		for(int i = 0; i < this.size; i++)
		{
			hash = 31 * hash + this.array[i].hashCode();
		}
		return hash;
	}

	/**
	 * Returns the index of the first occurrence of the specified element, or -1 if this list does not contain it.
	 * @param o the element to search for
	 * @return the index of the first occurrence, or -1
	 */
	@Override
	public int indexOf(Object o)
	{
		if(o == null)
		{
			return -1;
		}
		int i = 0;
		while(i < this.size && !(this.array[i].equals(o)))
		{
			i++;
		}
		if(i >= this.size)
		{
			return -1;
		}
		return i;
	}

	/**
	 * Returns true if this list contains no elements.
	 * @return true if empty
	 */
	@Override
	public boolean isEmpty()
	{
		return (this.size == 0);
	}

	/**
	 * Returns an iterator over the elements in this list in proper sequence.
	 * @return an iterator over this list
	 */
	@Override
	public Iterator<E> iterator()
	{
		return new Iterator<>()
		{
			private int cursor = 0;

			@Override
			public boolean hasNext()
			{
				return this.cursor < ArrayList.this.size;
			}

			@Override
			public E next()
			{
				if(!hasNext())
				{
					throw new NoSuchElementException();
				}
				return ArrayList.this.array[this.cursor++];
			}
		};
	}

	/**
	 * Returns the index of the last occurrence of the specified element, or -1 if this list does not contain it.
	 * @param o the element to search for
	 * @return the index of the last occurrence, or -1
	 */
	@Override
	public int lastIndexOf(Object o)
	{
		if(o == null)
		{
			return -1;
		}
		int index = this.size - 1;
		while(index >= 0 && !(this.array[index].equals(o)))
		{
			index--;
		}
		return index;
	}

	/**
	 * Returns a list iterator over the elements in this list.
	 * @return a list iterator over this list
	 */
	@Override
	public ListIterator<E> listIterator()
	{
		return new ListIterator<>()
		{
			private int cursor = 0;
			private int lastRet = -1;

			@Override
			public boolean hasNext()
			{
				return cursor < size;
			}

			@Override
			public E next()
			{
				if(!hasNext())
				{
					throw new NoSuchElementException();
				}
				lastRet = cursor;
				return array[cursor++];
			}

			@Override
			public boolean hasPrevious()
			{
				return cursor > 0;
			}

			@Override
			public E previous()
			{
				if(!hasPrevious())
				{
					throw new NoSuchElementException();
				}
				cursor--;
				lastRet = cursor;
				return array[cursor];
			}

			@Override
			public int nextIndex()
			{
				return cursor;
			}

			@Override
			public int previousIndex()
			{
				return cursor - 1;
			}

			@Override
			public void remove()
			{
				if(lastRet < 0)
				{
					throw new IllegalStateException();
				}
				ArrayList.this.remove(lastRet);
				if(lastRet < cursor)
				{
					cursor--;
				}
				lastRet = -1;
			}

			@Override
			public void set(E e)
			{
				if(lastRet < 0)
				{
					throw new IllegalStateException();
				}
				ArrayList.this.set(lastRet, e);
			}

			@Override
			public void add(E e)
			{
				ArrayList.this.add(cursor++, e);
				lastRet = -1;
			}
		};
	}

	/**
	 * Returns a list iterator over the elements in this list, starting at the specified position.
	 * @param index the starting position
	 * @return a list iterator over this list
	 * @throws IllegalArgumentException if index is less than 0 or greater than size()
	 */
	@Override
	public ListIterator<E> listIterator(int index)
	{
		if(index < 0 || index > size)
		{
			throw new IllegalArgumentException("Illegal Index: " + index);
		}
		return new ListIterator<>()
		{
			private int cursor = 0;
			private int lastRet = -1;

			@Override
			public boolean hasNext()
			{
				return cursor < size;
			}

			@Override
			public E next()
			{
				if(!hasNext())
				{
					throw new NoSuchElementException();
				}
				lastRet = cursor;
				return array[cursor++];
			}

			@Override
			public boolean hasPrevious()
			{
				return cursor > 0;
			}

			@Override
			public E previous()
			{
				if(!hasPrevious())
				{
					throw new NoSuchElementException();
				}
				cursor--;
				lastRet = cursor;
				return array[cursor];
			}

			@Override
			public int nextIndex()
			{
				return cursor;
			}

			@Override
			public int previousIndex()
			{
				return cursor - 1;
			}

			@Override
			public void remove()
			{
				if(lastRet < 0)
				{
					throw new IllegalStateException();
				}
				ArrayList.this.remove(lastRet);
				if(lastRet < cursor)
				{
					cursor--;
				}
				lastRet = -1;
			}

			@Override
			public void set(E e)
			{
				if(lastRet < 0)
				{
					throw new IllegalStateException();
				}
				ArrayList.this.set(lastRet, e);
			}

			@Override
			public void add(E e)
			{
				ArrayList.this.add(cursor++, e);
				lastRet = -1;
			}
		};
	}

	/**
	 * Removes the element at the specified position in this list.
	 * @param index the position of the element to remove
	 * @return the removed element
	 * @throws IllegalArgumentException if index is less than 0 or greater than or equal to size()
	 */
	@Override
	public E remove(int index)
	{
		if(index < 0 || index >= this.size)
		{
			throw new IllegalArgumentException("Illegal Index: " + index);
		}
		E removingValue = this.array[index];
		for(int i = index; i < this.size - 1; i++)
		{
			this.array[i] = this.array[i + 1];
		}
		this.array[this.size - 1] = null;
		this.size--;
		return removingValue;
	}

	/**
	 * Removes the first occurrence of the specified element from this list, if it is present.
	 * @param o the element to remove
	 * @return true if this list changed as a result of the call
	 */
	@Override
	public boolean remove(Object o)
	{
		if(o == null)
		{
			return false;
		}
		int index = 0;
		while(index < this.size && !(this.array[index].equals(o)))
		{
			index++;
		}
		if(index == this.size)
		{
			return false;
		}
		for(int i = index; i < this.size - 1; i++)
		{
			this.array[i] = this.array[i + 1];
		}
		this.array[this.size - 1] = null;
		this.size--;
		return true;
	}

	/**
	 * Removes from this list all of its elements that are contained in the specified collection.
	 * @param c the elements to remove
	 * @return true if this list changed as a result of the call
	 * @throws IllegalArgumentException if the collection is null
	 */
	@Override
	public boolean removeAll(Collection<?> c)
	{
		if(c == null)
		{
			throw new IllegalArgumentException("Illegal Collection");
		}
		if(c.isEmpty())
		{
			return false;
		}
		boolean listModified = false;
		Iterator<?> iterator = c.iterator();
		while(iterator.hasNext())
		{
			Object o = iterator.next();
			int i = 0;
			while(i < this.size)
			{
				if(this.array[i].equals(o))
				{
					for(int j = i; j < this.size - 1; j++)
					{
						this.array[j] = this.array[j + 1];
					}
					this.array[this.size - 1] = null;
					this.size--;
					listModified = true;
				}
				else
				{
					i++;
				}
			}
		}
		return listModified;
	}

	/**
	 * Removes and returns the first element of this list.
	 * @return the removed element
	 */
	@Override
	public E removeFirst()
	{
		if(this.size == 0)
		{
			throw new NoSuchElementException("This list is empty");
		}
		E value = this.array[0];
		for(int i = 0; i < this.size - 1; i++)
		{
			this.array[i] = this.array[i + 1];
		}
		this.array[this.size - 1] = null;
		this.size--;
		return value;
	}

	/**
	 * Removes all of the elements of this list that satisfy the given predicate.
	 * @param filter the condition that selects elements to remove
	 * @return true if this list changed as a result of the call
	 * @throws IllegalArgumentException if the predicate is null
	 */
	@Override
	public boolean removeIf(Predicate<? super E> filter)
	{
		if(filter == null)
		{
			throw new IllegalArgumentException("Illegal Predicate");
		}
		int write = 0;
		for(int read = 0; read < this.size; read++)
		{
			E element = this.array[read];
			if(!filter.test(element))
			{
				this.array[write++] = element;
			}
		}
		boolean changed = write != this.size;
		for(int i = write; i < this.size; i++)
		{
			this.array[i] = null;
		}
		this.size = write;
		return changed;
	}

	/**
	 * Removes and returns the last element of this list.
	 * @return the removed element
	 */
	@Override
	public E removeLast()
	{
		if(this.size == 0)
		{
			throw new NoSuchElementException("This list is empty");
		}
		E value = this.array[this.size - 1];
		this.array[this.size - 1] = null;
		this.size--;
		return value;
	}

	/**
	 * Removes from this list all of the elements whose index is between fromIndex, inclusive, and toIndex, exclusive.
	 * @param fromIndex the first index to remove
	 * @param toIndex the index after the last index to remove
	 */
	@Override
	protected void removeRange(int fromIndex, int toIndex)
	{
		if(fromIndex < 0)
		{
			throw new IllegalArgumentException("Illegal Index: " + fromIndex);
		}
		if(toIndex > this.size)
		{
			throw new IllegalArgumentException("Illegal Index: " + toIndex);
		}
		if(fromIndex > toIndex)
		{
			throw new IllegalArgumentException("Illegal Index: " + fromIndex + " > " + toIndex);
		}
		for(int i = fromIndex; i < toIndex; i++)
		{
			for(int j = fromIndex; j < this.size - 1; j++)
			{
				this.array[j] = this.array[j + 1];
			}
			this.array[this.size - 1] = null;
			this.size--;
		}
	}

	/**
	 * Retains only the elements in this list that are contained in the specified collection.
	 * @param c the elements to keep
	 * @return true if this list changed as a result of the call
	 * @throws IllegalArgumentException if the collection is null
	 */
	@Override
	public boolean retainAll(Collection<?> c)
	{
		if(c == null)
		{
			throw new IllegalArgumentException("Illegal Collection: " + c);
		}
		int write = 0;
		for(int read = 0; read < this.size; read++)
		{
			E element = this.array[read];
			if(c.contains(element))
			{
				this.array[write++] = element;
			}
		}
		boolean changed = write != this.size;
		for(int i = write; i < this.size; i++)
		{
			this.array[i] = null;
		}
		this.size = write;
		return changed;
	}

	/**
	 * Replaces the element at the specified position in this list with the specified element.
	 * @param index the position to replace
	 * @param element the new element
	 * @return the element previously at that position
	 * @throws IllegalArgumentException if index is less than 0 or greater than or equal to size()
	 */
	@Override
	public E set(int index, E element)
	{
		if(element == null)
		{
			throw new IllegalArgumentException("Illegal Element");
		}
		if(index < 0 || index >= this.size)
		{
			throw new IllegalArgumentException("Illegal Index: " + index);
		}
		E oldValue = this.array[index];
		this.array[index] = element;
		return oldValue;
	}

	/**
	 * Returns the number of elements in this list.
	 * @return the size of this list
	 */
	@Override
	public int size()
	{
		return this.size;
	}

	/**
	 * Creates a late-binding and fail-fast Spliterator over the elements in this list.
	 * @return a Spliterator over this list
	 */
	@Override
	public Spliterator<E> spliterator()
	{
		return new Spliterators.AbstractSpliterator<E>(this.size, Spliterator.ORDERED)
		{
			private int cursor = 0;

			@Override
			public boolean tryAdvance(Consumer<? super E> action)
			{
				if(cursor >= ArrayList.this.size)
				{
					return false;
				}
				action.accept(ArrayList.this.array[cursor++]);
				return true;
			}
		};
	}

	/**
	 * Returns a view of the portion of this list between fromIndex, inclusive, and toIndex, exclusive.
	 * @param fromIndex the start of the range, inclusive
	 * @param toIndex the end of the range, exclusive
	 * @return a view of that range
	 * @throws IllegalArgumentException if the indexes are out of range or fromIndex is greater than toIndex
	 */
	@Override
	public List<E> subList(int fromIndex, int toIndex)
	{
		if(fromIndex < 0)
		{
			throw new IllegalArgumentException("Illegal Index: " + fromIndex);
		}
		if(toIndex > this.size)
		{
			throw new IllegalArgumentException("Illegal Index: " + toIndex);
		}
		ArrayList<E> list = new ArrayList<>();
		for(int i = fromIndex; i < toIndex; i++)
		{
			list.add(this.array[i]);
		}
		return list;
	}

	/**
	 * Returns an array containing all of the elements in this list in proper sequence.
	 * @return an array of the elements
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Object[] toArray()
	{
		E[] newArray = (E[]) new Object[this.size];
		System.arraycopy(this.array, 0, newArray, 0, this.size);
		return newArray;
	}

	/**
	 * Returns an array containing all of the elements in this list, with the runtime type of the specified array.
	 * @param a the array to fill if it is large enough; otherwise a new array of the same type is allocated
	 * @return an array of the elements
	 * @throws IllegalArgumentException if a is null
	 */
	@SuppressWarnings("unchecked")
	@Override
	public <T> T[] toArray(T[] a)
	{
		if(a == null)
		{
			throw new IllegalArgumentException("Illegal Array: " + a);
		}
		if(a.length < this.size)
		{
			a = (T[]) java.lang.reflect.Array.newInstance(a.getClass().getComponentType(), this.size);
		}
		System.arraycopy(this.array, 0, a, 0, this.size);
		if(a.length > this.size)
		{
			a[this.size] = null;
		}
		return a;
	}

	/**
	 * Trims the capacity of this ArrayList instance to be the list's current size.
	 */
	@SuppressWarnings("unchecked")
	public void trimToSize()
	{
		int newCapacity = this.size;
		E[] newArray = (E[]) new Object[newCapacity];
		System.arraycopy(this.array, 0, newArray, 0, this.size);
		this.capacity = newCapacity;
		this.array = newArray;
	}

	/**
	 * Returns a String version of this ArrayList that is readable to the user
	 */
	@Override
	public String toString()
	{
		StringBuilder buff = new StringBuilder();
		buff.append("[");
		for(int i = 0; i < this.size; i++)
		{
			boolean isString = (this.array[i] instanceof String);
			boolean isCharacter = (this.array[i] instanceof Character);
			if(isString)
			{
				buff.append("\"").append(this.array[i]).append("\"");
			}
			else if(isCharacter)
			{
				buff.append("'").append(this.array[i]).append("'");
			}
			else
			{
				buff.append(this.array[i]);
			}
			if(i < this.size - 1)
			{
				buff.append(", ");
			}
		}
		buff.append("]");
		return buff.toString();
	}
}