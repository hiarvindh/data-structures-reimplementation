import java.util.NoSuchElementException;
/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This class declares all the methods necessary for the ListIterator class.
 */
public interface ListIterator<E> extends Iterator<E>
{
	/**
	 * Inserts an element before the cursor (optional operation).
	 *
	 * @param e the element to insert
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	default void add(E e)
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Returns true if there are more elements when traversing forward.
	 *
	 * @return true if next() would return an element
	 */
	@Override
	boolean hasNext();

	/**
	 * Returns true if there are more elements when traversing backward.
	 *
	 * @return true if previous() would return an element
	 */
	boolean hasPrevious();

	/**
	 * Returns the next element and advances the cursor.
	 *
	 * @return the next element
	 * @throws NoSuchElementException if there is no next element
	 */
	@Override
	E next();

	/**
	 * Returns the index of the element that next() would return, or the list size at the end.
	 *
	 * @return the next index
	 */
	int nextIndex();

	/**
	 * Returns the previous element and moves the cursor backward.
	 *
	 * @return the previous element
	 * @throws NoSuchElementException if there is no previous element
	 */
	E previous();

	/**
	 * Returns the index of the element that previous() would return, or -1 at the beginning.
	 *
	 * @return the previous index
	 */
	int previousIndex();

	/**
	 * Removes the last element returned by next() or previous() (optional operation).
	 *
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	@Override
	default void remove()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * Replaces the last element returned by next() or previous() (optional operation).
	 *
	 * @param e the replacement element
	 * @throws UnsupportedOperationException always, unless overridden
	 */
	default void set(E e)
	{
		throw new UnsupportedOperationException();
	}
}