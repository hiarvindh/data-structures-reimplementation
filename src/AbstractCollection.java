/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This class declares all the methods necessary for the AbstractCollection class.
 */
public abstract class AbstractCollection<E> implements Collection<E>
{
	/**
	 * Sole constructor, for use by subclass constructors.
	 */
	protected AbstractCollection()
	{
	}

	/**
	 * Ensures this collection contains the given element (optional operation).
	 *
	 * @param e the element to add
	 * @return true if this collection changed as a result of the call
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean add(E e)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Adds all elements of the given collection to this collection (optional operation).
	 *
	 * @param c the elements to add
	 * @return true if this collection changed as a result of the call
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean addAll(Collection<? extends E> c)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Removes all elements from this collection (optional operation).
	 *
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public void clear()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns true if this collection contains the given element.
	 *
	 * @param o the element to look for
	 * @return true if the element is present
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean contains(Object o)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns true if this collection contains every element of the given collection.
	 *
	 * @param c the collection to check
	 * @return true if all of its elements are present
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean containsAll(Collection<?> c)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns true if this collection has no elements.
	 *
	 * @return true if empty
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean isEmpty()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns an iterator over the elements of this collection. Subclasses must implement this.
	 *
	 * @return an iterator over this collection
	 */
	@Override
	public abstract Iterator<E> iterator();

	/**
	 * Removes a single instance of the given element, if present (optional operation).
	 *
	 * @param o the element to remove
	 * @return true if this collection changed as a result of the call
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean remove(Object o)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Removes every element that is also contained in the given collection (optional operation).
	 *
	 * @param c the elements to remove
	 * @return true if this collection changed as a result of the call
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean removeAll(Collection<?> c)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Retains only the elements that are also contained in the given collection (optional operation).
	 *
	 * @param c the elements to keep
	 * @return true if this collection changed as a result of the call
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public boolean retainAll(Collection<?> c)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns an array containing all elements of this collection.
	 *
	 * @return an array of the elements
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public Object[] toArray()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns an array containing all elements of this collection, with the runtime type of the given array.
	 *
	 * @param a the array to fill if it is large enough; otherwise a new array of the same type is allocated
	 * @return an array of the elements
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public <T> T[] toArray(T[] a)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns a string representation of this collection.
	 *
	 * @return a string representation of this collection
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	public String toString()
	{
		throw new UnsupportedOperationException();
	}
}