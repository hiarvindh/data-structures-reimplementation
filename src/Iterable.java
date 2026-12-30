import java.util.Spliterator;
import java.util.function.Consumer;

/**
 * @author arvindhvelrajan
 * @param <T> This is the variable making this a generic interface.
 * This interface declares all the methods necessary to be extended into other methods.
 */
public interface Iterable<T>
{
	/**
	 * Performs the action provided for each of the elements not yet processed
	 *
	 * @param action the action to be performed for each value yet to be parsed by the iterator
	 * @throws NullPointerException if no action is provided
	 */
	default void forEach(Consumer<? super T> action)
	{
		throw new UnsupportedOperationException("Will not be implemented for Iterable. Implement at own will.");
	}

	/**
	 * Returns an iterator over elements of type T.
	 */
	Iterator<T> iterator();

	/**
	 * Creates a Spliterator over the elements described by this Iterable.
	 */
	default Spliterator<T> spliterator()
	{
		throw new UnsupportedOperationException("Will not be implemented for Iterable. Implement at own will.");
	}
}
