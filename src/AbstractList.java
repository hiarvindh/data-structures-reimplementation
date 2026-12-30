/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This class declares all the methods necessary for the AbstractList class.
 */
import java.util.ListIterator;

public abstract class AbstractList<E> extends AbstractCollection<E> implements List<E>
{
	/**
	 * The number of times this list has been structurally modified. Subclasses that want
	 * fail-fast iterators increment this in add(int, E) and remove(int).
	 */
	protected transient int modCount = 0;

	/**
	 * Sole constructor, for use by subclass constructors.
	 */
	protected AbstractList()
	{
	}

	/**
	 * Inserts an element at the given position (optional operation). Subclasses that allow
	 * insertion must override this.
	 *
	 * @param index the position at which to insert
	 * @param element the element to insert
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public void add(int index, E element)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Appends an element to the end of this list. The default calls add(size(), e).
	 *
	 * @param e the element to append
	 * @return true, as specified by Collection.add
	 */
	@Override
	public boolean add(E e)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Inserts all elements of the given collection at the given position, one at a time.
	 *
	 * @param index the position at which to insert the first element
	 * @param c the elements to insert
	 * @return true if this list changed
	 */
	@Override
	public boolean addAll(int index, Collection<? extends E> c)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Removes all elements from this list. The default calls removeRange(0, size()).
	 */
	@Override
	public void clear()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Compares this list with another object for equality: both must be lists with the same
	 * elements in the same order.
	 *
	 * @param o the object to compare with
	 * @return true if o is an equal list
	 */
	@Override
	public boolean equals(Object o)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns the element at the given position. Subclasses must implement this.
	 *
	 * @param index the position of the element
	 * @return the element at that position
	 * @throws IndexOutOfBoundsException if index is out of range
	 */
	@Override
	public abstract E get(int index);

	/**
	 * Returns the hash code for this list, computed from its elements in order.
	 *
	 * @return the hash code
	 */
	@Override
	public int hashCode()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns the lowest index at which the given element appears, or -1 if it doesn't appear.
	 *
	 * @param o the element to search for
	 * @return the index of the first occurrence, or -1
	 */
	@Override
	public int indexOf(Object o)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns an iterator over the elements of this list, in order.
	 *
	 * @return an iterator over this list
	 */
	@Override
	public Iterator<E> iterator()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns the highest index at which the given element appears, or -1 if it doesn't appear.
	 *
	 * @param o the element to search for
	 * @return the index of the last occurrence, or -1
	 */
	@Override
	public int lastIndexOf(Object o)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns a list iterator positioned at the start of this list. The default calls listIterator(0).
	 *
	 * @return a list iterator over this list
	 */
	@Override
	public ListIterator<E> listIterator()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns a list iterator positioned at the given index.
	 *
	 * @param index the starting position
	 * @return a list iterator over this list
	 * @throws IndexOutOfBoundsException if index is less than 0 or greater than size()
	 */
	@Override
	public ListIterator<E> listIterator(int index)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Removes the element at the given position (optional operation). Subclasses that allow
	 * removal must override this.
	 *
	 * @param index the position of the element to remove
	 * @return the removed element
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public E remove(int index)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Removes the elements from fromIndex (inclusive) to toIndex (exclusive).
	 *
	 * @param fromIndex the first index to remove
	 * @param toIndex the index after the last index to remove
	 */
	protected void removeRange(int fromIndex, int toIndex)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Replaces the element at the given position (optional operation). Subclasses that allow
	 * replacement must override this.
	 *
	 * @param index the position to replace
	 * @param element the new element
	 * @return the element previously at that position
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public E set(int index, E element)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns a view of the part of this list from fromIndex (inclusive) to toIndex (exclusive).
	 *
	 * @param fromIndex the start of the range, inclusive
	 * @param toIndex the end of the range, exclusive
	 * @return a view of that range
	 * @throws IndexOutOfBoundsException if the indexes are out of range
	 * @throws IllegalArgumentException if fromIndex is greater than toIndex
	 */
	@Override
	public List<E> subList(int fromIndex, int toIndex)
	{
		throw new UnsupportedOperationException();
	}
}