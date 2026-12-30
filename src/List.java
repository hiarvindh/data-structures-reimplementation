import java.util.Arrays;
import java.util.Comparator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.UnaryOperator;

/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This interface declares all the methods necessary for the List interface.
 */
public interface List<E> extends SequencedCollection<E>
{
	/**
	 * Inserts an element at the given position (optional operation).
	 *
	 * @param index the position at which to insert
	 * @param element the element to insert
	 * @throws IndexOutOfBoundsException if index is less than 0 or greater than size()
	 */
	void add(int index, E element);

	/**
	 * Appends an element to the end of this list (optional operation).
	 *
	 * @param e the element to append
	 * @return true, as specified by Collection.
	 */
	boolean add(E e);

	/**
	 * Inserts all elements of the given collection at the given position (optional operation).
	 *
	 * @param index the position at which to insert the first element
	 * @param c the elements to insert
	 * @return true if this list changed
	 * @throws IndexOutOfBoundsException if index is less than 0 or greater than size()
	 */
	boolean addAll(int index, Collection<? extends E> c);

	/**
	 * Appends all elements of the given collection to the end of this list (optional operation).
	 *
	 * @param c the elements to append
	 * @return true if this list changed
	 */
	boolean addAll(Collection<? extends E> c);

	/**
	 * Adds an element to the front of this list. The default calls add(0, e).
	 *
	 * @param e the element to add
	 */
	@Override
	default void addFirst(E e)
	{
		add(0, e);
	}

	/**
	 * Adds an element to the end of this list. The default calls add(e).
	 *
	 * @param e the element to add
	 */
	@Override
	default void addLast(E e)
	{
		add(e);
	}

	/**
	 * Removes all elements from this list (optional operation).
	 */
	void clear();

	/**
	 * Returns true if this list contains the given element.
	 *
	 * @param o the element to look for
	 * @return true if the element is present
	 */
	boolean contains(Object o);

	/**
	 * Returns true if this list contains every element of the given collection.
	 *
	 * @param c the collection to check
	 * @return true if all of its elements are present
	 */
	boolean containsAll(Collection<?> c);

	/**
	 * Returns an unmodifiable list with the elements of the given collection, in iteration order.
	 *
	 * @param coll the source collection
	 * @return an unmodifiable list of those elements
	 * @throws NullPointerException if coll is null or contains a null element
	 */
	static <E> List<E> copyOf(Collection<? extends E> coll)
	{
		throw new UnsupportedOperationException("copyOf");
	}

	/**
	 * Compares this list with another object for equality.
	 *
	 * @param o the object to compare with
	 * @return true if o is a list with equal elements in the same order
	 */
	boolean equals(Object o);

	/**
	 * Returns the element at the given position.
	 *
	 * @param index the position of the element
	 * @return the element at that position
	 * @throws IndexOutOfBoundsException if index is less than 0 or not less than size()
	 */
	E get(int index);

	/**
	 * Returns the first element of this list.
	 *
	 * @return the first element
	 * @throws NoSuchElementException if this list is empty
	 */
	@Override
	default E getFirst()
	{
		if (isEmpty())
		{
			throw new NoSuchElementException();
		}
		return get(0);
	}

	/**
	 * Returns the last element of this list.
	 *
	 * @return the last element
	 * @throws NoSuchElementException if this list is empty
	 */
	@Override
	default E getLast()
	{
		if (isEmpty())
		{
			throw new NoSuchElementException();
		}
		return get(size() - 1);
	}

	/**
	 * Returns the hash code for this list.
	 *
	 * @return the hash code
	 */
	int hashCode();

	/**
	 * Returns the lowest index at which the given element appears, or -1 if it doesn't appear.
	 *
	 * @param o the element to search for
	 * @return the index of the first occurrence, or -1
	 */
	int indexOf(Object o);

	/**
	 * Returns true if this list has no elements.
	 *
	 * @return true if empty
	 */
	boolean isEmpty();

	/**
	 * Returns an iterator over the elements in this list, in order.
	 *
	 * @return an iterator over this list
	 */
	@Override
	Iterator<E> iterator();

	/**
	 * Returns the highest index at which the given element appears, or -1 if it doesn't appear.
	 *
	 * @param o the element to search for
	 * @return the index of the last occurrence, or -1
	 */
	int lastIndexOf(Object o);

	/**
	 * Returns a list iterator positioned at the start of this list.
	 *
	 * @return a list iterator over this list
	 */
	ListIterator<E> listIterator();

	/**
	 * Returns a list iterator positioned at the given index.
	 *
	 * @param index the starting position
	 * @return a list iterator over this list
	 * @throws IndexOutOfBoundsException if index is less than 0 or greater than size()
	 */
	ListIterator<E> listIterator(int index);

	/**
	 * Returns an unmodifiable list with zero elements.
	 *
	 * @param <E> the element type
	 * @return an empty list
	 */
	static <E> List<E> of()
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * Returns an unmodifiable list with one element.
	 *
	 * @param <E> the element type
	 * @param e1 the element
	 * @return a list containing that element
	 * @throws NullPointerException if the element is null
	 */
	static <E> List<E> of(E e1)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * Returns an unmodifiable list with any number of elements.
	 *
	 * @param <E> the element type
	 * @param elements the elements
	 * @return a list containing those elements
	 * @throws NullPointerException if any element, or the array, is null
	 */
	@SafeVarargs
	static <E> List<E> of(E... elements)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of two elements
	 */
	static <E> List<E> of(E e1, E e2)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of three elements
	 */
	static <E> List<E> of(E e1, E e2, E e3)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of four elements
	 */
	static <E> List<E> of(E e1, E e2, E e3, E e4)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of five elements
	 */
	static <E> List<E> of(E e1, E e2, E e3, E e4, E e5)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of six elements
	 */
	static <E> List<E> of(E e1, E e2, E e3, E e4, E e5, E e6)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of seven elements
	 */
	static <E> List<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of eight elements
	 */
	static <E> List<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of nine elements
	 */
	static <E> List<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * @return an unmodifiable list of ten elements
	 */
	static <E> List<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10)
	{
		throw new UnsupportedOperationException("of");
	}

	/**
	 * Removes the element at the given position (optional operation).
	 *
	 * @param index the position of the element to remove
	 * @return the removed element
	 * @throws IndexOutOfBoundsException if index is less than 0 or not less than size()
	 */
	E remove(int index);

	/**
	 * Removes the first occurrence of the given element, if present (optional operation).
	 *
	 * @param o the element to remove
	 * @return true if this list changed
	 */
	@Override
	boolean remove(Object o);

	/**
	 * Removes every element that is also contained in the given collection (optional operation).
	 *
	 * @param c the elements to remove
	 * @return true if this list changed
	 */
	@Override
	boolean removeAll(Collection<?> c);

	/**
	 * Removes and returns the first element (optional operation). The default calls remove(0).
	 *
	 * @return the removed element
	 * @throws NoSuchElementException if this list is empty
	 */
	@Override
	default E removeFirst()
	{
		if (isEmpty())
		{
			throw new NoSuchElementException();
		}
		return remove(0);
	}

	/**
	 * Removes and returns the last element (optional operation).
	 *
	 * @return the removed element
	 * @throws NoSuchElementException if this list is empty
	 */
	@Override
	default E removeLast()
	{
		if (isEmpty())
		{
			throw new NoSuchElementException();
		}
		return remove(size() - 1);
	}

	/**
	 * Replaces each element with the result of applying the operator to it (optional operation).
	 *
	 * @param operator the function to apply to each element
	 * @throws NullPointerException if operator is null
	 */
	default void replaceAll(UnaryOperator<E> operator)
	{
		Objects.requireNonNull(operator);
		ListIterator<E> it = listIterator();
		while (it.hasNext())
		{
			it.set(operator.apply(it.next()));
		}
	}

	/**
	 * Retains only the elements that are also contained in the given collection (optional operation).
	 *
	 * @param c the elements to keep
	 * @return true if this list changed
	 */
	@Override
	boolean retainAll(Collection<?> c);

	/**
	 * Returns a reverse-ordered view of this list.
	 *
	 * @return a reversed view of this list
	 */
	@Override
	default List<E> reversed()
	{
		throw new UnsupportedOperationException("reversed");
	}

	/**
	 * Replaces the element at the given position (optional operation).
	 *
	 * @param index the position to replace
	 * @param element the new element
	 * @return the element previously at that position
	 * @throws IndexOutOfBoundsException if index is less than 0 or not less than size()
	 */
	E set(int index, E element);

	/**
	 * Returns the number of elements in this list.
	 *
	 * @return the size of this list
	 */
	@Override
	int size();

	/**
	 * Sorts this list with the given comparator (optional operation). A null comparator means natural ordering.
	 *
	 * @param c the comparator, or null for natural ordering
	 * @throws ClassCastException if the elements cannot be compared
	 */
	default void sort(Comparator<? super E> c)
	{
		@SuppressWarnings("unchecked")
		E[] array = (E[]) toArray();
		Arrays.sort(array, c);
		ListIterator<E> it = listIterator();
		for (E e : array)
		{
			it.next();
			it.set(e);
		}
	}

	/**
	 * Creates a Spliterator over the elements in this list.
	 *
	 * @return a Spliterator over this list
	 */
	@Override
	@SuppressWarnings("unchecked")
	default Spliterator<E> spliterator()
	{
		return (Spliterator<E>) Spliterators.spliterator(toArray(), Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED);
	}

	/**
	 * Returns a view of the part of this list from fromIndex (inclusive) to toIndex (exclusive).
	 *
	 * @param fromIndex the start of the range, inclusive
	 * @param toIndex the end of the range, exclusive
	 * @return a view of that range
	 * @throws IndexOutOfBoundsException if the indexes are out of range
	 */
	List<E> subList(int fromIndex, int toIndex);

	/**
	 * Returns an array containing all elements of this list, in order.
	 *
	 * @return an array of the elements
	 */
	@Override
	Object[] toArray();

	/**
	 * Returns an array containing all elements of this list, in order, with the runtime type of the given array.
	 *
	 * @param a the array to fill if it is large enough; otherwise a new array of the same type is allocated
	 * @return an array of the elements
	 * @throws NullPointerException if a is null
	 * @throws ArrayStoreException if an element's type is not assignable to the array's component type
	 */
	@Override
	<T> T[] toArray(T[] a);
}