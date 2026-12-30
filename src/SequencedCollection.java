import java.util.NoSuchElementException;

/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This interface declares all the methods necessary to be extended into other methods.
 */
public interface SequencedCollection<E> extends Collection<E>
{
	/**
	 * Adds an element to the front of this collection (optional operation).
	 * Afterward the element is the first one in encounter order.
	 *
	 * @param e the element to add
	 * @throws UnsupportedOperationException if this collection does not support adding at the front
	 */
	default void addFirst(E e)
	{
		throw new UnsupportedOperationException("addFirst");
	}

	/**
	 * Adds an element to the end of this collection (optional operation).
	 * Afterward the element is the last one in encounter order.
	 *
	 * @param e the element to add
	 * @throws UnsupportedOperationException if this collection does not support adding at the end
	 */
	default void addLast(E e)
	{
		throw new UnsupportedOperationException("addLast");
	}

	/**
	 * Returns the first element in encounter order.
	 *
	 * @return the first element of this collection
	 * @throws NoSuchElementException if this collection is empty
	 */
	default E getFirst()
	{
		return iterator().next();
	}

	/**
	 * Returns the last element in encounter order.
	 *
	 * @return the last element of this collection
	 * @throws NoSuchElementException if this collection is empty
	 */
	default E getLast()
	{
		return reversed().iterator().next();
	}

	/**
	 * Removes and returns the first element in encounter order (optional operation).
	 *
	 * @return the removed element
	 * @throws NoSuchElementException if this collection is empty
	 * @throws UnsupportedOperationException if this collection does not support removal
	 */
	default E removeFirst()
	{
		Iterator<E> it = iterator();
		E element = it.next();
		it.remove();
		return element;
	}

	/**
	 * Removes and returns the last element in encounter order (optional operation).
	 *
	 * @return the removed element
	 * @throws NoSuchElementException if this collection is empty
	 * @throws UnsupportedOperationException if this collection does not support removal
	 */
	default E removeLast()
	{
		Iterator<E> it = reversed().iterator();
		E element = it.next();
		it.remove();
		return element;
	}

	/**
	 * Returns a view of this collection with the encounter order reversed.
	 * Changes to the view are written through to this collection when the implementation allows it.
	 *
	 * @return a reverse-ordered view of this collection
	 */
	SequencedCollection<E> reversed();
}