/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This class declares all the methods necessary for the AbstractSequentialList class.
 */
public abstract class AbstractSequentialList<E> extends AbstractList<E>
{
	/**
	 * Sole constructor, for use by subclass constructors.
	 */
	protected AbstractSequentialList()
	{
	}

	/**
	 * Inserts an element at the given position (optional operation).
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
	 * Inserts all elements of the given collection at the given position (optional operation).
	 *
	 * @param index the position at which to insert the first element
	 * @param c the elements to insert
	 * @return true if this list changed as a result of the call
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean addAll(int index, Collection<? extends E> c)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns the element at the given position.
	 *
	 * @param index the position of the element
	 * @return the element at that position
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	public E get(int index)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns an iterator over the elements of this list, in order.
	 *
	 * @return an iterator over this list
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public Iterator<E> iterator()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns a list iterator positioned at the given index. Subclasses must implement this.
	 *
	 * @param index the starting position
	 * @return a list iterator over this list
	 * @throws IndexOutOfBoundsException if index is less than 0 or greater than size()
	 */
	public abstract ListIterator<E> listIterator(int index);

	/**
	 * Removes the element at the given position (optional operation).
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
	 * Replaces the element at the given position (optional operation).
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
}