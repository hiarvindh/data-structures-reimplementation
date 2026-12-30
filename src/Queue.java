import java.util.NoSuchElementException;

/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This class declares all the methods necessary for the Queue interface.
 */
public interface Queue<E> extends Collection<E>
{
	/**
	 * Inserts the specified element if it can be added without violating capacity restrictions.
	 *
	 * @param e the element to add
	 * @return true, as specified by Collection.add
	 * @throws IllegalStateException if no space is currently available
	 */
	boolean add(E e);

	/**
	 * Inserts the specified element if it can be added immediately without violating capacity restrictions.
	 *
	 * @param e the element to add
	 * @return true if the element was added, otherwise false
	 */
	boolean offer(E e);

	/**
	 * Retrieves and removes the head of this queue.
	 *
	 * @return the head of this queue
	 * @throws NoSuchElementException if this queue is empty
	 */
	E remove();

	/**
	 * Retrieves and removes the head of this queue, or returns null if this queue is empty.
	 *
	 * @return the head of this queue, or null if empty
	 */
	E poll();

	/**
	 * Retrieves, but does not remove, the head of this queue.
	 *
	 * @return the head of this queue
	 * @throws NoSuchElementException if this queue is empty
	 */
	E element();

	/**
	 * Retrieves, but does not remove, the head of this queue, or returns null if this queue is empty.
	 *
	 * @return the head of this queue, or null if empty
	 */
	E peek();
}
