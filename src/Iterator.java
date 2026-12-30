
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This interface declares all the methods necessary to be extended into other methods.
 */
public interface Iterator<E>
{
	/**
	 * Performs the action provided for each of the elements not yet processed
	 *
	 * @param action the action to be performed for each value yet to be parsed by the iterator
	 * @throws NullPointerException if no action is provided
	 */
	default void forEachRemaining(Consumer<? super E> action)
	{
		throw new UnsupportedOperationException("Not implemented yet");
	}
	/**
	 * @return true if the iteration has more elements
	 */
	boolean hasNext();

	/**
	 * @return the next element in the iteration
	 * @throws NoSuchElementException if the iteration has no more elements
	 */
	E next();

	/**
	 * Removes the last element returned by next() from the underlying collection.
	 *
	 * @throws UnsupportedOperationException if the remove operation is not supported by this iterator
	 * @throws IllegalStateException if next() has not been called, or remove() was already called after the last call to next()
	 */
	default void remove()
	{
		throw new UnsupportedOperationException("remove");
	}
}
