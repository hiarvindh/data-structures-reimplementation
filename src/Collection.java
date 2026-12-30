import java.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * @author arvindhvelrajan
 * @param <E> This is the variable making this a generic interface.
 * This interface declares all the methods necessary to be extended into other methods.
 */
public interface Collection<E> extends Iterable<E>
{
	/**
	 * Ensures that this collection contains the specified element (optional operation).
	 *
	 * @param e the value to be added to this collection
	 * @return true if the operation is successful
	 * @throws IllegalArgumentException if a null element is provided
	 */
	boolean add(E e);

	/**
	 * Adds all of the elements in the specified collection to this collection (optional operation).
	 *
	 * @param c collection of values to add to this collection
	 * @return true if the operation is successful
	 * @throws IllegalArgumentException if a null collection is provided or the collection contains null values
	 */
	boolean addAll(Collection<? extends E> c);

	/**
	 * Removes all of the elements from this collection (optional operation).
	 */
	void clear();

	/**
	 * Returns true if this collection contains the specified element.
	 *
	 * @param o the object to find the existence of in this
	 * @return true if this object is non-null and exists in this collection false otherwise
	 */
	boolean contains(Object o);

	/**
	 * Returns true if this collection contains all of the elements in the specified collection.
	 *
	 * @param c collection of values to find the existence of in this collection
	 * @return true if all the values in the provided collection are in this collection, false otherwise
	 * @throws IllegalArgumentException if a null collection is provided
	 */
	boolean containsAll(Collection<?> c);

	/**
	 * Compares the specified object with this collection for equality.
	 *
	 * @param o the Object to compare with this object for equality
	 * @return true if they are equal, false otherwise
	 * @throws IllegalArgumentException if no Object is provided or the provided Object is null
	 */
	@Override
	boolean equals(Object o);

	/**
	 * Returns the hash code value for this collection.
	 */
	@Override
	int hashCode();

	/**
	 * Returns true if this collection contains no elements.
	 */
	boolean isEmpty();

	/**
	 * Returns an iterator over the elements in this collection.
	 */
	@Override
	Iterator<E> iterator();

	/**
	 * Returns a possibly parallel Stream with this collection as its source.
	 */
	default Stream<E> parallelStream()
	{
		return StreamSupport.stream(spliterator(), false);
	}

	/**
	 * Removes a single instance of the specified element from this collection, if it is present (optional operation).
	 *
	 * @param o the Object to find the first occurrence of
	 * @return true if this collection has been modified
	 * false otherwise
	 */
	boolean remove(Object o);

	/**
	 * Removes all of this collection's elements that are also contained in the specified collection (optional operation).
	 * @param c Collection of values to remove if existent in this collection
	 * @return true if this collection has been modified, false otherwise
	 * @throws IllegalArgumentException if the provided collection is null
	 */
	boolean removeAll(Collection<?> c);

	/**
	 * Removes all of the elements of this collection that satisfy the given predicate (optional operation).
	 * @param filter the condition to remove values
	 * @return true if this collection has been modified, false otherwise
	 */
	default boolean removeIf(Predicate<? super E> filter)
	{
		throw new UnsupportedOperationException("Will not be implemented for Collection. Implement at own will.");
	}

	/**
	 * Retains only the elements in this collection that are contained in the specified collection (optional operation).
	 * @param c Collection of values to keep if found in this collection
	 * @return true if this collection has been modified, false otherwise
	 */
	boolean retainAll(Collection<?> c);

	/**
	 * Returns the number of elements in this collection.
	 */
	int size();

	/**
	 * Creates a Spliterator over the elements in this collection.
	 */
	@Override
	default Spliterator<E> spliterator()
	{
		throw new UnsupportedOperationException("Will not be implemented for Collection. Implement at own will.");
	}

	/**
	 * Returns a sequential Stream with this collection as its source.
	 */
	default Stream<E> stream()
	{
		return StreamSupport.stream(spliterator(), false);
	}

	/**
	 * Returns an array containing all of the elements in this collection.
	 */
	Object[] toArray();

	/**
	 * Returns an array containing all of the elements in this collection,
	 * using the provided generator function to allocate the returned array.
	 *
	 * @param generator a function which produces a new array of the desired type and the provided length
	 * @return an array containing all of the elements in this collection
	 */
	default <T> T[] toArray(IntFunction<T[]> generator)
	{
		return toArray(generator.apply(0));
	}

	/**
	 * Returns an array containing all of the elements in this collection;
	 * the runtime type of the returned array is that of the specified array.
	 *
	 * @param a the array into which the elements of this collection are to be stored,
	 * if it is big enough; otherwise, a new array of the same runtime type is allocated for this purpose
	 * @return an array containing all of the elements in this collection
	 * @throws NullPointerException if the specified array is null
	 * @throws ArrayStoreException if the runtime type of any element in this collection
	 * is not assignable to the runtime type of the specified array
	 */
	<T> T[] toArray(T[] a);
}
