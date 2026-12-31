import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;

/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic class.
 * This class declares all the methods necessary for the ArrayList class.
 */
public class LinkedList<E> extends AbstractSequentialList<E> implements List<E>, Deque<E>, Cloneable, Serializable
{
	// This built-in class declares the Node structure.
	private final class Node<E>
	{
		private Node<E> previous;
		private E data;
		private Node<E> next;

		public Node(E value)
		{
			this.previous = null;
			this.data = value;
			this.next = null;
		}
	}

	// The 3 following variables control this LinkedList structure.
	private int size;
	private Node<E> head;
	private Node<E> tail;

	/**
	 * Constructs an empty list.
	 */
	public LinkedList()
	{
		this.size = 0;
		this.head = null;
		this.tail = null;
	}

	/**
	 * Constructs a list containing the elements of the specified collection, in the order they are returned by the collection's iterator.
	 * @param c Collection of values to initialize this LinkedList object with
	 * @throws IllegalArgumentException if the provided collection is null or contains null values
	 */
	public LinkedList(Collection<? extends E> c)
	{
		if(c == null || c.contains(null))
		{
			throw new IllegalArgumentException("This LinkedList cannot contain null values");
		}
		Node<E> newNode;
		this.size = 0;
		this.head = null;
		this.tail = null;
		Iterator<? extends E> iterator = c.iterator();
		while(iterator.hasNext())
		{
			newNode = new Node<>(iterator.next());
			if(head == null)
			{
				head = newNode;
				tail = newNode;
			}
			else
			{
				tail.next = newNode;
				newNode.previous = tail;
				tail = tail.next;
			}
			this.size++;
		}
	}

	/**
	 * Inserts the specified element at the specified position in this list.
	 * @param index the location at which to add the provided value
	 * @param element the value to be added to the specified location
	 * @throws IllegalArgumentException if element is null
	 * @throws IndexOutOfBoundsException if the provided index is out of bounds
	 */
	@Override
	public void add(int index, E element)
	{
		if(element == null)
		{
			throw new IllegalArgumentException("This LinkedList cannot add null values");
		}
		if(index < 0 || index > this.size)
		{
			throw new IndexOutOfBoundsException("Index (" + index + ") is out of bounds");
		}
		Node<E> newNode = new Node<>(element);
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else if(index == 0)
		{
			head.previous = newNode;
			newNode.next = head;
			head = head.previous;
		}
		else if(index == this.size)
		{
			tail.next = newNode;
			newNode.previous = tail;
			tail = tail.next;
		}
		else
		{
			Node<E> current = head;
			for(int i = 0; i < index - 1; i++)
			{
				current = current.next;
			}
			newNode.next = current.next;
			newNode.previous = current;
			current.next.previous = newNode;
			current.next = newNode;
		}
		this.size++;
	}

	/**
	 * Appends the specified element to the end of this list.
	 * @param e the element to be appended to this list
	 * @return true (as specified by Collection.add)
	 * @throws IllegalArgumentException if element is null
	 */
	@Override
	public boolean add(E e)
	{
		if(e == null)
		{
			throw new IllegalArgumentException("This LinkedList cannot add null values");
		}
		Node<E> newNode = new Node<>(e);
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			tail.next = newNode;
			newNode.previous = tail;
			tail = tail.next;
		}
		this.size++;
		return true;
	}

	/**
	 * Inserts all of the elements in the specified collection into this list, starting at the specified position.
	 * @param index the position at which to insert the first element from the specified collection
	 * @param c the collection containing elements to be added to this list
	 * @return true if this list changed as a result of the call
	 * @throws IllegalArgumentException if the collection is null or contains a null element
	 * @throws IndexOutOfBoundsException if the provided index is out of bounds
	 */
	@Override
	public boolean addAll(int index, Collection<? extends E> c)
	{
		if(c == null || c.contains(null))
		{
			throw new IllegalArgumentException("This LinkedList cannot add null values");
		}
		if(index < 0 || index > size)
		{
			throw new IndexOutOfBoundsException("Index (" + index + ") is out of bounds");
		}
		if(c.isEmpty())
		{
			return false;
		}
		Node<E> current = head;
		Iterator<? extends E> iterator = c.iterator();
		Node<E> newNode;
		if(index == 0)
		{
			boolean addedOne = false;
			while(iterator.hasNext())
			{
				newNode = new Node<>(iterator.next());
				if(!addedOne)
				{
					head.previous = newNode;
					newNode.next = head;
					head = head.previous;
					current = head;
					addedOne = true;
				}
				else
				{
					newNode.next = current.next;
					newNode.previous = current;
					current.next.previous = newNode;
					current.next = newNode;
				}
				this.size++;
			}
		}
		else if(index == this.size)
		{
			while(iterator.hasNext())
			{
				newNode = new Node<>(iterator.next());
				if(tail == null)
				{
					head = newNode;
					tail = newNode;
				}
				else
				{
					tail.next = newNode;
					newNode.previous = tail;
					tail = tail.next;
				}
				this.size++;
			}
		}
		else
		{
			current = head;
			for(int i = 0; i < index - 1; i++)
			{
				current = current.next;
			}
			while(iterator.hasNext())
			{
				newNode = new Node<>(iterator.next());
				newNode.next = current.next;
				newNode.previous = current;
				current.next.previous = newNode;
				current.next = newNode;
				current = current.next;
				this.size++;
			}
		}
		return true;
	}

	/**
	 * Appends all of the elements in the specified collection to the end of this list, in the order
	 * that they are returned by the specified collection's iterator.
	 * @param c the collection containing elements to be added to this list
	 * @return true if this list changed as a result of the call
	 * @throws IllegalArgumentException if the collection is null or contains a null element
	 */
	@Override
	public boolean addAll(Collection<? extends E> c)
	{
		if(c == null || c.contains(null))
		{
			throw new IllegalArgumentException("This LinkedList cannot add null values");
		}
		if(c.isEmpty())
		{
			return false;
		}
		Iterator<? extends E> iterator = c.iterator();
		Node<E> newNode;
		while(iterator.hasNext())
		{
			newNode = new Node<>(iterator.next());
			if(tail == null)
			{
				head = newNode;
				tail = newNode;
			}
			else
			{
				tail.next = newNode;
				newNode.previous = tail;
				tail = tail.next;
			}
			this.size++;
		}
		return true;
	}

	/**
	 * Inserts the specified element at the beginning of this list.
	 * @param e the element to add
	 * @throws IllegalArgumentException if element is null
	 */
	@Override
	public void addFirst(E e)
	{
		if(e == null)
		{
			throw new IllegalArgumentException("This LinkedList cannot add null values");
		}
		Node<E> newNode = new Node<>(e);
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			head.previous = newNode;
			newNode.next = head;
			head = head.previous;
		}
		this.size++;
	}

	/**
	 * Appends the specified element to the end of this list.
	 * @param e the element to add
	 * @throws IllegalArgumentException if element is null
	 */
	@Override
	public void addLast(E e)
	{
		if(e == null)
		{
			throw new IllegalArgumentException("This LinkedList cannot add null values");
		}
		Node<E> newNode = new Node<>(e);
		if(tail == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			tail.next = newNode;
			newNode.previous = tail;
			tail = tail.previous;
		}
		this.size++;
	}

	/**
	 * Removes all of the elements from this list.
	 */
	@Override
	public void clear()
	{
		this.size = 0;
		this.head = null;
		this.tail = null;
	}

	/**
	 * Returns a shallow copy of this LinkedList.
	 */
	@Override
	public Object clone()
	{
		LinkedList<E> list = new LinkedList<>();
		for(Node<E> current = head; current != null; current = current.next)
		{
			list.add(current.data);
		}
		return list;
	}

	/**
	 * Returns true if this list contains the specified element.
	 * @param o the Object to find the existence of in this list
	 */
	@Override
	public boolean contains(Object o)
	{
		if(o == null)
		{
			return false;
		}
		Node<E> current = head;
		while(current != null && !(current.data.equals(o)))
		{
			current = current.next;
		}
		return current != null;
	}

	/**
	 * Returns true if this list contains all the elements in the specified collection
	 * @param c collection of values to find the existence of
	 */
	@Override
	public boolean containsAll(Collection<?> c)
	{
		if(c == null)
		{
			throw new IllegalArgumentException("You MUST provide a collection of values to find the existence of in this list");
		}
		Iterator<?> iterator = c.iterator();
		while(iterator.hasNext())
		{
			Object value = iterator.next();
			if(value == null)
			{
				return false;
			}
			Node<E> current = head;
			while(current != null && !(value.equals(current.data)))
			{
				current = current.next;
			}
			if(current == null)
			{
				return false;
			}
		}
		return true;
	}

	/**
	 * Returns an iterator over the elements in this deque in reverse sequential order.
	 */
	@Override
	public Iterator<E> descendingIterator()
	{
		return new Iterator<>()
		{
			private Node<E> current = tail;
			private Node<E> lastReturned = null;

			/**
			 * Performs the action provided for each of the elements not yet processed
			 *
			 * @param action the action to be performed for each value yet to be parsed by the iterator
			 * @throws IllegalArgumentException if no action is provided
			 */
			@Override
			public void forEachRemaining(Consumer<? super E> action)
			{
				if(action == null)
				{
					throw new IllegalArgumentException("Illegal Action: " + action);
				}
				while(current != null)
				{
					action.accept(current.data);
				}
			}
			/**
			 * @return true if the iteration has more elements
			 */
			@Override
			public boolean hasNext()
			{
				return current != null;
			}

			/**
			 * @return the next element in the iteration
			 * @throws NoSuchElementException if the iteration has no more elements
			 */
			@Override
			public E next()
			{
				if(current == null)
				{
					throw new NoSuchElementException();
				}
				lastReturned = current;
				current = current.previous;
				return lastReturned.data;
			}

			/**
			 * Removes the last element returned by next() from the underlying collection.
			 *
			 * @throws UnsupportedOperationException if the remove operation is not supported by this iterator
			 * @throws IllegalStateException if next() has not been called, or remove() was already called after the last call to next()
			 */
			@Override
			public void remove()
			{
				if(lastReturned == null)
				{
					throw new IllegalStateException();
				}
				else if(lastReturned.previous == null)
				{
					head = head.next;
					lastReturned.next = null;
					head.previous = null;
				}
				else if(lastReturned.next == null)
				{
					tail = tail.previous;
					lastReturned.previous = null;
					tail.next = null;
				}
				else
				{
					lastReturned.previous.next = lastReturned.next;
					lastReturned.next.previous = lastReturned.previous;
					lastReturned.previous = null;
					lastReturned.next = null;
				}
				size--;
				lastReturned = null;
			}
		};
	}

	/**
	 * Retrieves, but does not remove, the head (first element) of this list.
	 */
	@Override
	public E element()
	{
		if(head == null)
		{
			throw new NoSuchElementException("This doubly linked list is empty");
		}
		return head.data;
	}

	/**
	 * Returns the element at the specified position in this list.
	 *
	 * @param index the location at which to retrieve a value from
	 * @throws IndexOutOfBoundsException if the provided index is out of bounds
	 */
	@Override
	public E get(int index)
	{
		if(index < 0 || index >= this.size)
		{
			throw new IndexOutOfBoundsException("Index (" + index + ") is out of bounds");
		}
		Node<E> current = head;
		for(int i = 0; i < index; i++)
		{
			current = current.next;
		}
		return current.data;
	}

	/**
	 * Returns the first element in this list.
	 * @throws NoSuchElementException if this list is empty
	 */
	@Override
	public E getFirst()
	{
		if(head == null)
		{
			throw new NoSuchElementException("This doubly linked list is empty");
		}
		return head.data;
	}

	/**
	 * Returns the last element in this list.
	 * @throws NoSuchElementException if this list is empty
	 */
	@Override
	public E getLast()
	{
		if(tail == null)
		{
			throw new NoSuchElementException("This doubly linked list is empty");
		}
		return tail.data;
	}

	/**
	 * Returns the index of the first occurrence of the specified element in this list, or -1 if this list does not contain the element.
	 * @param o the Object to find the first occurrence of
	 */
	@Override
	public int indexOf(Object o)
	{
		if(o == null)
		{
			return -1;
		}
		Node<E> current = head;
		for(int i = 0; i < this.size; i++)
		{
			if(current.data.equals(o))
			{
				return i;
			}
			current = current.next;
		}
		return -1;
	}

	/**
	 * Returns true if this list is empty, false otherwise
	 */
	@Override
	public boolean isEmpty()
	{
		return this.size == 0;
	}

	/**
	 * @return an iterator over the elements in this LinkedList in chronological order
	 */
	@Override
	public Iterator<E> iterator()
	{
		return new Iterator<>()
		{
			private Node<E> current = head;
			private Node<E> lastReturned = null;

			/**
			 * Performs the action provided for each of the elements not yet processed
			 *
			 * @param action the action to be performed for each value yet to be parsed by the iterator
			 * @throws IllegalArgumentException if no action is provided
			 */
			@Override
			public void forEachRemaining(Consumer<? super E> action)
			{
				if(action == null)
				{
					throw new IllegalArgumentException("Illegal Action: " + action);
				}
				while(current != null)
				{
					action.accept(current.data);
				}
			}

			/**
			 * @return true if the iteration has more elements
			 */
			@Override
			public boolean hasNext()
			{
				return current != null;
			}

			/**
			 * @return the next element in the iteration
			 * @throws NoSuchElementException if the iteration has no more elements
			 */
			@Override
			public E next()
			{
				if(current == null)
				{
					throw new NoSuchElementException("This iterator has reached the end of this doubly linked list");
				}
				lastReturned = current;
				current = current.next;
				return lastReturned.data;
			}

			/**
			 * Removes the last element returned by next() from the underlying collection.
			 *
			 * @throws UnsupportedOperationException if the remove operation is not supported by this iterator
			 * @throws IllegalStateException if next() has not been called, or remove() was already called after the last call to next()
			 */
			@Override
			public void remove()
			{
				if(lastReturned == null)
				{
					throw new IllegalStateException("Call next() before calling remove()");
				}
				else if(lastReturned.previous == null)
				{
					head = head.next;
					lastReturned.next = null;
					head.previous = null;
				}
				else if(lastReturned.next == null)
				{
					tail = tail.previous;
					lastReturned.previous = null;
					tail.next = null;
				}
				else
				{
					lastReturned.previous.next = lastReturned.next;
					lastReturned.next.previous = lastReturned.previous;
					lastReturned.previous = null;
					lastReturned.next = null;
				}
				size--;
				lastReturned = null;
			}
		};
	}

	/**
	 * Returns the index of the last occurrence of the specified element in this list, or -1 if this list does not contain the element.
	 * @param o the Object to find the last occurrence of
	 * @return the location of the last occurrence of the provided Object
	 */
	@Override
	public int lastIndexOf(Object o)
	{
		if(o == null)
		{
			return -1;
		}
		int i = this.size - 1;
		Node<E> current = tail;
		while(i >= 0 && !(current.data.equals(o)))
		{
			i--;
			current = current.previous;
		}
		return i;
	}

	/**
	 * Returns a list-iterator of the elements in this list (in proper sequence)
	 */
	@Override
	public ListIterator<E> listIterator()
	{
		return new ListIterator<>()
		{
			private Node<E> current = head;
			private Node<E> lastReturned = null;
			private int currentIndex = 0;

			/**
			 * Inserts an element before the cursor (optional operation).
			 *
			 * @param e the element to insert
			 * @throws UnsupportedOperationException always, unless overridden
			 */
			public void add(E e)
			{
				if(e == null)
				{
					throw new IllegalArgumentException("Illegal Element: " + e);
				}
				Node<E> pred = (current == null) ? tail : current.previous;
				Node<E> newNode = new Node<>(e);
				if(pred == null)
				{
					head = newNode;
				}
				else
				{
					pred.next = newNode;
				}
				if(current == null)
				{
					tail = newNode;
				}
				else
				{
					current.previous = newNode;
				}
				size++;
				currentIndex++;
				lastReturned = null;
			}

			/**
			 * Returns true if there are more elements when traversing forward.
			 *
			 * @return true if next() would return an element
			 */
			@Override
			public boolean hasNext()
			{
				return current != null;
			}

			/**
			 * Returns true if there are more elements when traversing backward.
			 *
			 * @return true if previous() would return an element
			 */
			public boolean hasPrevious()
			{
				return current.previous != null;
			}

			/**
			 * Returns the next element and advances the cursor.
			 *
			 * @return the next element
			 * @throws NoSuchElementException if there is no next element
			 */
			@Override
			public E next()
			{
				if(current == null)
				{
					throw new NoSuchElementException("This list has no more elements to traverse");
				}
				lastReturned = current;
				current = current.next;
				currentIndex++;
				return lastReturned.data;
			}

			/**
			 * Returns the index of the element that next() would return, or the list size at the end.
			 *
			 * @return the next index
			 */
			public int nextIndex()
			{
				return currentIndex;
			}

			/**
			 * Returns the previous element and moves the cursor backward.
			 *
			 * @return the previous element
			 * @throws NoSuchElementException if there is no previous element
			 */
			public E previous()
			{
				if(current.previous == null)
				{
					throw new NoSuchElementException("This list has no more elements to traverse");
				}
				current = current.previous;
				lastReturned = current;
				currentIndex--;
				return lastReturned.data;
			}

			/**
			 * Returns the index of the element that previous() would return, or -1 at the beginning.
			 *
			 * @return the previous index
			 */
			public int previousIndex()
			{
				return currentIndex - 1;
			}

			/**
			 * Removes the last element returned by next() or previous() (optional operation).
			 *
			 * @throws UnsupportedOperationException always, unless overridden
			 */
			@Override
			public void remove()
			{
				if(lastReturned == null)
				{
					throw new IllegalStateException("You must call previous() or next() before calling remove()");
				}
				else if(lastReturned.previous == null)
				{
					head = head.next;
					lastReturned.next = null;
					head.previous = null;
				}
				else if(lastReturned.next == null)
				{
					tail = tail.previous;
					lastReturned.previous = null;
					tail.next = null;
				}
				else
				{
					lastReturned.previous.next = lastReturned.next;
					lastReturned.next.previous = lastReturned.previous;
					lastReturned.previous = null;
					lastReturned.next = null;
				}
				size--;
				lastReturned = null;
			}

			/**
			 * Replaces the last element returned by next() or previous() (optional operation).
			 *
			 * @param e the replacement element
			 * @throws IllegalArgumentException if the provided replacement value is null
			 */
			@Override
			public void set(E e)
			{
				if(e == null)
				{
					throw new IllegalArgumentException("Illegal Argument: " + e);
				}
				lastReturned.data = e;
			}
		};
	}

	/**
	 * Returns a list-iterator of the elements in this list (in proper sequence), starting at the specified position in the list.
	 * @param index the location from which to start this list-iterator from
	 * @throws IndexOutOfBoundsException if the provided index is out of bounds
	 */
	@Override
	public ListIterator<E> listIterator(int index)
	{
		if(index < 0 || index > this.size)
		{
			throw new IndexOutOfBoundsException("Index (" + index + ") is out of bounds");
		}
		return new ListIterator<>()
		{
			private Node<E> current = head;
			private Node<E> lastReturned = null;
			private int currentIndex = index;

			/**
			 * Inserts an element before the cursor (optional operation).
			 *
			 * @param e the element to insert
			 * @throws UnsupportedOperationException always, unless overridden
			 */
			public void add(E e)
			{
				if(e == null)
				{
					throw new IllegalArgumentException("Illegal Element: " + e);
				}
				Node<E> pred = (current == null) ? tail : current.previous;
				Node<E> newNode = new Node<>(e);
				if(pred == null)
				{
					head = newNode;
				}
				else
				{
					pred.next = newNode;
				}
				if(current == null)
				{
					tail = newNode;
				}
				else
				{
					current.previous = newNode;
				}
				size++;
				currentIndex++;
				lastReturned = null;
			}

			/**
			 * Returns true if there are more elements when traversing forward.
			 *
			 * @return true if next() would return an element
			 */
			@Override
			public boolean hasNext()
			{
				return current != null;
			}

			/**
			 * Returns true if there are more elements when traversing backward.
			 *
			 * @return true if previous() would return an element
			 */
			public boolean hasPrevious()
			{
				return current.previous != null;
			}

			/**
			 * Returns the next element and advances the cursor.
			 *
			 * @return the next element
			 * @throws NoSuchElementException if there is no next element
			 */
			@Override
			public E next()
			{
				if(current == null)
				{
					throw new NoSuchElementException("This list has no more elements to traverse");
				}
				lastReturned = current;
				current = current.next;
				currentIndex++;
				return lastReturned.data;
			}

			/**
			 * Returns the index of the element that next() would return, or the list size at the end.
			 *
			 * @return the next index
			 */
			public int nextIndex()
			{
				return currentIndex;
			}

			/**
			 * Returns the previous element and moves the cursor backward.
			 *
			 * @return the previous element
			 * @throws NoSuchElementException if there is no previous element
			 */
			public E previous()
			{
				if(current.previous == null)
				{
					throw new NoSuchElementException("This list has no more elements to traverse");
				}
				current = current.previous;
				lastReturned = current;
				currentIndex--;
				return lastReturned.data;
			}

			/**
			 * Returns the index of the element that previous() would return, or -1 at the beginning.
			 *
			 * @return the previous index
			 */
			public int previousIndex()
			{
				return currentIndex - 1;
			}

			/**
			 * Removes the last element returned by next() or previous() (optional operation).
			 *
			 * @throws UnsupportedOperationException always, unless overridden
			 */
			@Override
			public void remove()
			{
				if(lastReturned == null)
				{
					throw new IllegalStateException("You must call previous() or next() before calling remove()");
				}
				else if(lastReturned.previous == null)
				{
					head = head.next;
					lastReturned.next = null;
					head.previous = null;
				}
				else if(lastReturned.next == null)
				{
					tail = tail.previous;
					lastReturned.previous = null;
					tail.next = null;
				}
				else
				{
					lastReturned.previous.next = lastReturned.next;
					lastReturned.next.previous = lastReturned.previous;
					lastReturned.previous = null;
					lastReturned.next = null;
				}
				size--;
				lastReturned = null;
			}

			/**
			 * Replaces the last element returned by next() or previous() (optional operation).
			 *
			 * @param e the replacement element
			 * @throws IllegalArgumentException if the provided replacement value is null
			 */
			@Override
			public void set(E e)
			{
				if(e == null)
				{
					throw new IllegalArgumentException("Illegal Argument: " + e);
				}
				lastReturned.data = e;
			}
		};
	}

	/**
	 * Adds the specified element as the tail (last element) of this list.
	 * @param e the element to add
	 * @return true if the element was added
	 * @throws IllegalArgumentException if element is null
	 */
	@Override
	public boolean offer(E e)
	{
		if(e == null)
		{
			throw new IllegalArgumentException("Illegal Argument: " + e);
		}
		Node<E> newNode = new Node<>(e);
		if(tail == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			tail.next = newNode;
			newNode.previous = tail;
			tail = tail.next;
		}
		this.size++;
		return true;
	}

	/**
	 * Inserts the specified element at the front of this list.
	 * @param e the element to add
	 * @return true if the element was added
	 * @throws IllegalArgumentException if element is null
	 */
	@Override
	public boolean offerFirst(E e)
	{
		if(e == null)
		{
			throw new IllegalArgumentException("Illegal Argument: " + e);
		}
		Node<E> newNode = new Node<>(e);
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			head.previous = newNode;
			newNode.next = head;
			head = head.previous;
		}
		this.size++;
		return true;
	}

	/**
	 * Inserts the specified element at the end of this list.
	 * @param e the element to add
	 * @return true if the element was added
	 * @throws IllegalArgumentException if element is null
	 */
	@Override
	public boolean offerLast(E e)
	{
		if(e == null)
		{
			throw new IllegalArgumentException("Illegal Argument: " + e);
		}
		Node<E> newNode = new Node<>(e);
		if(tail == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			tail.next = newNode;
			newNode.previous = tail;
			tail = tail.next;
		}
		this.size++;
		return true;
	}

	/**
	 * Retrieves, but does not remove, the head (first element) of this list.
	 */
	@Override
	public E peek()
	{
		if(head == null)
		{
			return null;
		}
		else
		{
			return head.data;
		}
	}

	/**
	 * Retrieves, but does not remove, the first element of this list, or returns null if this list is empty.
	 */
	@Override
	public E peekFirst()
	{
		if(head == null)
		{
			return null;
		}
		else
		{
			return head.data;
		}
	}

	/**
	 * Retrieves, but does not remove, the last element of this list, or returns null if this list is empty.
	 */
	@Override
	public E peekLast()
	{
		if(tail == null)
		{
			return null;
		}
		else
		{
			return tail.data;
		}
	}

	/**
	 * Retrieves and removes the head (first element) of this list.
	 */
	@Override
	public E poll()
	{
		if(head == null)
		{
			return null;
		}
		Node<E> removingNode = head;
		head = head.next;
		removingNode.next = null;
		if(head == null)
		{
			tail = null;
		}
		else
		{
			head.previous = null;
		}
		this.size--;
		return removingNode.data;
	}

	/**
	 * Retrieves and removes the first element of this list, or returns null if this list is empty.
	 */
	@Override
	public E pollFirst()
	{
		if(head == null)
		{
			return null;
		}
		Node<E> removingNode = head;
		head = head.next;
		removingNode.next = null;
		if(head == null)
		{
			tail = null;
		}
		else
		{
			head.previous = null;
		}
		this.size--;
		return removingNode.data;
	}

	/**
	 * Retrieves and removes the last element of this list, or returns null if this list is empty.
	 */
	@Override
	public E pollLast()
	{
		if(tail == null)
		{
			return null;
		}
		Node<E> removingNode = tail;
		tail = tail.previous;
		removingNode.previous = null;
		if(tail == null)
		{
			head = null;
		}
		else
		{
			tail.next = null;
		}
		this.size--;
		return removingNode.data;
	}

	/**
	 * Pops an element from the stack represented by this list.
	 */
	@Override
	public E pop()
	{
		if(head == null)
		{
			throw new NoSuchElementException("This LinkedList is empty");
		}
		Node<E> removingNode = head;
		head = head.next;
		removingNode.next = null;
		if(head == null)
		{
			tail = null;
		}
		else
		{
			head.previous = null;
		}
		this.size--;
		return removingNode.data;
	}

	/**
	 * Pushes an element onto the stack represented by this list.
	 * @param e the element to push
	 * @throws IllegalArgumentException if element is null
	 */
	@Override
	public void push(E e)
	{
		if(e == null)
		{
			throw new IllegalArgumentException("Illegal Argument: " + e);
		}
		Node<E> newNode = new Node<>(e);
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			head.previous = newNode;
			newNode.next = head;
			head = head.previous;
		}
		this.size++;
	}

	/**
	 * Retrieves and removes the head (first element) of this list.
	 * @throws NoSuchElementException if this list is already empty
	 */
	@Override
	public E remove()
	{
		if(head == null)
		{
			throw new NoSuchElementException("This LinkedList is empty");
		}
		Node<E> removingNode = head;
		head = head.next;
		removingNode.next = null;
		if(head == null)
		{
			tail = null;
		}
		else
		{
			head.previous = null;
		}
		this.size--;
		return removingNode.data;
	}

	/**
	 * Removes the element at the specified position in this list.
	 * @param index the location at which to remove a value from
	 * @throws IndexOutOfBoundsException if the provided index is out of bounds
	 */
	@Override
	public E remove(int index)
	{
		if(index < 0 || index >= this.size)
		{
			throw new IndexOutOfBoundsException("Index (" + index + ") is out of bounds");
		}
		Node<E> removingNode = head;
		for(int i = 0; i < index; i++)
		{
			removingNode = removingNode.next;
		}
		if(removingNode.previous == null && removingNode.next == null)
		{
			head = null;
			tail = null;
		}
		else if(removingNode.previous == null)
		{
			head = head.next;
			removingNode.next = null;
			head.previous = null;
		}
		else if(removingNode.next == null)
		{
			tail = tail.previous;
			removingNode.previous = null;
			tail.next = null;
		}
		else
		{
			removingNode.previous.next = removingNode.next;
			removingNode.next.previous = removingNode.previous;
			removingNode.previous = null;
			removingNode.next = null;
		}
		this.size--;
		return removingNode.data;
	}

	/**
	 * Removes the first occurrence of the specified element from this list, if it is present.
	 * @param o the value to be removed
	 */
	@Override
	public boolean remove(Object o)
	{
		if(o == null)
		{
			return false;
		}
		Node<E> removingNode = head;
		while(removingNode != null && !(removingNode.data.equals(o)))
		{
			removingNode = removingNode.next;
		}
		if(removingNode == null)
		{
			return false;
		}
		else if(removingNode.previous == null && removingNode.next == null)
		{
			this.size = 0;
			head = null;
			tail = null;
		}
		else if(removingNode.previous == null)
		{
			head = head.next;
			removingNode.next = null;
			head.previous = null;
		}
		else if(removingNode.next == null)
		{
			tail = tail.previous;
			removingNode.previous = null;
			tail.next = null;
		}
		else
		{
			removingNode.previous.next = removingNode.next;
			removingNode.next.previous = removingNode.previous;
			removingNode.previous = null;
			removingNode.next = null;
		}
		this.size--;
		return true;
	}

	/**
	 * Removes and returns the first element from this list.
	 * @throws NoSuchElementException if this list is already empty
	 */
	@Override
	public E removeFirst()
	{
		if(head == null)
		{
			throw new NoSuchElementException("This LinkedList is empty");
		}
		Node<E> removingNode = head;
		head = head.next;
		removingNode.next = null;
		head.previous = null;
		this.size--;
		return removingNode.data;
	}

	/**
	 * Removes the first occurrence of the specified element in this list (when traversing the list from head to tail).
	 * @param o the object to find and remove the first occurrence of
	 * @return true if this list has been structurally modified, false otherwise
	 */
	@Override
	public boolean removeFirstOccurrence(Object o)
	{
		if(o == null)
		{
			return false;
		}
		Node<E> removingNode = head;
		while(removingNode != null && !(removingNode.data.equals(o)))
		{
			removingNode = removingNode.next;
		}
		if(removingNode == null)
		{
			return false;
		}
		else if(removingNode.previous == null && removingNode.next == null)
		{
			this.size = 0;
			head = null;
			tail = null;
		}
		else if(removingNode.previous == null)
		{
			head = head.next;
			removingNode.next = null;
			head.previous = null;
		}
		else if(removingNode.next == null)
		{
			tail = tail.previous;
			removingNode.previous = null;
			tail.next = null;
		}
		else
		{
			removingNode.previous.next = removingNode.next;
			removingNode.next.previous = removingNode.previous;
			removingNode.previous = null;
			removingNode.next = null;
		}
		this.size--;
		return true;
	}

	/**
	 * Removes and returns the last element from this list.
	 * @throws NoSuchElementException if this list is already empty
	 */
	@Override
	public E removeLast()
	{
		if(tail == null)
		{
			throw new NoSuchElementException("This LinkedList is empty");
		}
		Node<E> removingNode = tail;
		tail = tail.previous;
		removingNode.previous = null;
		if(tail == null)
		{
			head = null;
		}
		else
		{
			tail.next = null;
		}
		this.size--;
		return removingNode.data;
	}

	/**
	 * Removes the last occurrence of the specified element in this list (when traversing the list from head to tail).
	 * @param o the object to find and remove the last occurrence of
	 * @return true if this list has been structurally modified, false otherwise
	 */
	@Override
	public boolean removeLastOccurrence(Object o)
	{
		if(o == null)
		{
			return false;
		}
		Node<E> removingNode = tail;
		while(removingNode != null && !(removingNode.data.equals(o)))
		{
			removingNode = removingNode.previous;
		}
		if(removingNode == null)
		{
			return false;
		}
		else if(removingNode.previous == null && removingNode.next == null)
		{
			this.size = 0;
			head = null;
			tail = null;
		}
		else if(removingNode.previous == null)
		{
			head = head.next;
			removingNode.next = null;
			head.previous = null;
		}
		else if(removingNode.next == null)
		{
			tail = tail.previous;
			removingNode.previous = null;
			tail.next = null;
		}
		else
		{
			removingNode.previous.next = removingNode.next;
			removingNode.next.previous = removingNode.previous;
			removingNode.previous = null;
			removingNode.next = null;
		}
		this.size--;
		return true;
	}

	/**
	 * Removes every element that is also contained in the given collection (optional operation).
	 *
	 * @param c the elements to remove
	 * @return true if this list changed
	 */
	@Override
	public boolean removeAll(Collection<?> c)
	{
		if(c == null)
		{
			throw new IllegalArgumentException("Illegal Collection: " + c);
		}
		boolean changed = false;
		Node<E> current = head;
		while(current != null)
		{
			Node<E> nextNode = current.next;
			if(c.contains(current.data))
			{
				if(current.previous == null)
				{
					head = nextNode;
				}
				else
				{
					current.previous.next = nextNode;
				}
				if(nextNode == null)
				{
					tail = current.previous;
				}
				else
				{
					nextNode.previous = current.previous;
				}
				current.previous = null;
				current.next = null;
				size--;
				changed = true;
			}
			current = nextNode;
		}
		return changed;
	}

	/**
	 * Returns a reverse-ordered view of this collection.
	 */
	@Override
	public LinkedList<E> reversed()
	{
		return new LinkedList<>()
		{
			@Override
			public void addFirst(E e)
			{
				LinkedList.this.addLast(e);
			}

			@Override
			public void addLast(E e)
			{
				LinkedList.this.addFirst(e);
			}

			@Override
			public E getFirst()
			{
				return LinkedList.this.getLast();
			}

			@Override
			public E getLast()
			{
				return LinkedList.this.getFirst();
			}

			@Override
			public E removeFirst()
			{
				return LinkedList.this.removeLast();
			}

			@Override
			public E removeLast()
			{
				return LinkedList.this.removeFirst();
			}

			@Override
			public LinkedList<E> reversed()
			{
				return LinkedList.this;
			}

			@Override
			public int size()
			{
				return LinkedList.this.size();
			}
		};
	}

	/**
	 * Replaces the element at the specified position in this list with the specified element.
	 * @param index the index of the element to replace
	 * @param element the element to be stored at the specified position
	 * @return the element previously at the specified position
	 * @throws IllegalArgumentException if element is null
	 * @throws IndexOutOfBoundsException if the provided index is out of bounds
	 */
	@Override
	public E set(int index, E element)
	{
		if(element == null)
		{
			throw new IllegalArgumentException("Illegal Argument: " + element);
		}
		if(index < 0 || index >= this.size)
		{
			throw new IndexOutOfBoundsException("Index (" + index + ") out of bounds");
		}
		Node<E> current = head;
		E value = current.data;
		if(index == 0)
		{
			current.data = element;
		}
		else if(index == this.size - 1)
		{
			current = tail;
			value = current.data;
			current.data = element;
		}
		else
		{
			for(int i = 0; i < index; i++)
			{
				current = current.next;
			}
			value = current.data;
			current.data = element;
		}
		return value;
	}

	/**
	 * Returns the number of elements in this list.
	 */
	@Override
	public int size()
	{
		return this.size;
	}

	/**
	 * Creates a late-binding and fail-fast Spliterator over the elements in this list.
	 */
	@Override
	public Spliterator<E> spliterator()
	{
		return new Spliterators.AbstractSpliterator<E>(this.size, Spliterator.ORDERED)
		{
			private Node<E> current = head;

			@Override
			public boolean tryAdvance(Consumer<? super E> action)
			{
				if(current == null)
				{
					return false;
				}
				action.accept(current.data);
				current = current.next;
				return true;
			}
		};
	}

	/**
	 * Returns an array containing all of the elements in this list in proper sequence (from first to last element).
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Object[] toArray()
	{
		E[] values = (E[]) new Object[this.size];
		Node<E> current = head;
		for(int i = 0; i < this.size; i++)
		{
			values[i] = current.data;
			current = current.next;
		}
		return values;
	}

	/**
	 * Returns an array containing all of the elements in this list in proper sequence (from first to last element); the runtime type of the returned array is that of the specified array.
	 * @param a an array of type T[] whose runtime we must mimic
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
		int i = 0;
		for(Node<E> current = head; current != null; current = current.next)
		{
			a[i++] = (T) current.data;
		}
		if(a.length > this.size)
		{
			a[this.size] = null;
		}
		return a;
	}

	/**
	 * Returns a readable and formatted String version of this LinkedList
	 */
	@Override
	public String toString()
	{
		StringBuilder buff = new StringBuilder();
		for(Node<E> current = head; current != null; current = current.next)
		{
			if(current.data instanceof String)
			{
				buff.append("\"").append(current.data).append("\"");
			}
			else if(current.data instanceof Character)
			{
				buff.append("'").append(current.data).append("'");
			}
			else
			{
				buff.append(current.data);
			}
			if(current.next != null)
			{
				buff.append(" <--> ");
			}
		}
		return buff.toString();
	}
}
