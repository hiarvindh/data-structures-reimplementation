import java.util.NoSuchElementException;

/**
 * @author arvindhvelrajan
 * @param <E> the type of elements held in this deque.
 */
public interface Deque<E> extends Queue<E>
{
	/**
	 * Inserts the specified element at the front of this deque if it can be added without violating
	 * capacity restrictions. Unlike offerFirst, this method fails only by throwing an exception.
	 *
	 * @param e the element to add
	 * @throws IllegalStateException if no space is currently available
	 * @throws ClassCastException if the class of the element prevents it from being added
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 * @throws IllegalArgumentException if some property of the element prevents it from being added
	 */
	void addFirst(E e);

	/**
	 * Inserts the specified element at the end of this deque if it can be added without violating
	 * capacity restrictions. Equivalent to add. Unlike offerLast, this method fails only by throwing an exception.
	 *
	 * @param e the element to add
	 * @throws IllegalStateException if no space is currently available
	 * @throws ClassCastException if the class of the element prevents it from being added
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 * @throws IllegalArgumentException if some property of the element prevents it from being added
	 */
	void addLast(E e);

	/**
	 * Inserts the specified element at the front of this deque if it can be added immediately without
	 * violating capacity restrictions. Generally preferable to addFirst for capacity-restricted deques.
	 *
	 * @param e the element to add
	 * @return true if the element was added, otherwise false
	 * @throws ClassCastException if the class of the element prevents it from being added
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 * @throws IllegalArgumentException if some property of the element prevents it from being added
	 */
	boolean offerFirst(E e);

	/**
	 * Inserts the specified element at the end of this deque if it can be added immediately without
	 * violating capacity restrictions. Generally preferable to addLast for capacity-restricted deques.
	 *
	 * @param e the element to add
	 * @return true if the element was added, otherwise false
	 * @throws ClassCastException if the class of the element prevents it from being added
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 * @throws IllegalArgumentException if some property of the element prevents it from being added
	 */
	boolean offerLast(E e);

	/**
	 * Retrieves and removes the first element of this deque. Differs from pollFirst only in that
	 * it throws an exception if the deque is empty.
	 *
	 * @return the head of this deque
	 * @throws NoSuchElementException if this deque is empty
	 */
	E removeFirst();

	/**
	 * Retrieves and removes the last element of this deque. Differs from pollLast only in that
	 * it throws an exception if the deque is empty.
	 *
	 * @return the tail of this deque
	 * @throws NoSuchElementException if this deque is empty
	 */
	E removeLast();

	/**
	 * Retrieves and removes the first element of this deque, or returns null if this deque is empty.
	 *
	 * @return the head of this deque, or null if empty
	 */
	E pollFirst();

	/**
	 * Retrieves and removes the last element of this deque, or returns null if this deque is empty.
	 *
	 * @return the tail of this deque, or null if empty
	 */
	E pollLast();

	/**
	 * Retrieves, but does not remove, the first element of this deque. Differs from peekFirst only in
	 * that it throws an exception if the deque is empty.
	 *
	 * @return the head of this deque
	 * @throws NoSuchElementException if this deque is empty
	 */
	E getFirst();

	/**
	 * Retrieves, but does not remove, the last element of this deque. Differs from peekLast only in
	 * that it throws an exception if the deque is empty.
	 *
	 * @return the tail of this deque
	 * @throws NoSuchElementException if this deque is empty
	 */
	E getLast();

	/**
	 * Retrieves, but does not remove, the first element of this deque, or returns null if empty.
	 *
	 * @return the head of this deque, or null if empty
	 */
	E peekFirst();

	/**
	 * Retrieves, but does not remove, the last element of this deque, or returns null if empty.
	 *
	 * @return the tail of this deque, or null if empty
	 */
	E peekLast();

	/**
	 * Removes the first occurrence of the specified element from this deque, if present.
	 * Elements are compared using Objects.equals.
	 *
	 * @param o the element to remove
	 * @return true if this deque changed as a result of the call
	 * @throws ClassCastException if the class of the element is incompatible with this deque
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 */
	boolean removeFirstOccurrence(Object o);

	/**
	 * Removes the last occurrence of the specified element from this deque, if present.
	 * Elements are compared using Objects.equals.
	 *
	 * @param o the element to remove
	 * @return true if this deque changed as a result of the call
	 * @throws ClassCastException if the class of the element is incompatible with this deque
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 */
	boolean removeLastOccurrence(Object o);

	/**
	 * Inserts the specified element at the tail of this deque if it can be added without violating
	 * capacity restrictions. Equivalent to addLast.
	 *
	 * @param e the element to add
	 * @return true, as specified by Collection.add
	 * @throws IllegalStateException if no space is currently available
	 * @throws ClassCastException if the class of the element prevents it from being added
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 * @throws IllegalArgumentException if some property of the element prevents it from being added
	 */
	boolean add(E e);

	/**
	 * Inserts the specified element at the tail of this deque if it can be added immediately without
	 * violating capacity restrictions. Equivalent to offerLast.
	 *
	 * @param e the element to add
	 * @return true if the element was added, otherwise false
	 * @throws ClassCastException if the class of the element prevents it from being added
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 * @throws IllegalArgumentException if some property of the element prevents it from being added
	 */
	boolean offer(E e);

	/**
	 * Retrieves and removes the head of this deque. Equivalent to removeFirst.
	 *
	 * @return the head of this deque
	 * @throws NoSuchElementException if this deque is empty
	 */
	E remove();

	/**
	 * Retrieves and removes the head of this deque, or returns null if empty. Equivalent to pollFirst.
	 *
	 * @return the head of this deque, or null if empty
	 */
	E poll();

	/**
	 * Retrieves, but does not remove, the head of this deque. Equivalent to getFirst.
	 *
	 * @return the head of this deque
	 * @throws NoSuchElementException if this deque is empty
	 */
	E element();

	/**
	 * Retrieves, but does not remove, the head of this deque, or returns null if empty.
	 * Equivalent to peekFirst.
	 *
	 * @return the head of this deque, or null if empty
	 */
	E peek();

	/**
	 * Adds all elements of the specified collection to the tail of this deque, as if by calling
	 * addLast on each one, in the order the collection's iterator returns them.
	 *
	 * @param c the elements to add
	 * @return true if this deque changed as a result of the call
	 * @throws IllegalStateException if not all elements can be added due to capacity restrictions
	 * @throws ClassCastException if the class of an element prevents it from being added
	 * @throws NullPointerException if the collection or any of its elements is null and this deque
	 *         does not permit nulls
	 * @throws IllegalArgumentException if some property of an element prevents it from being added
	 */
	boolean addAll(Collection<? extends E> c);

	/**
	 * Pushes an element onto the stack represented by this deque, at the head. Equivalent to addFirst.
	 *
	 * @param e the element to push
	 * @throws IllegalStateException if no space is currently available
	 * @throws ClassCastException if the class of the element prevents it from being added
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 * @throws IllegalArgumentException if some property of the element prevents it from being added
	 */
	void push(E e);

	/**
	 * Pops an element from the stack represented by this deque, removing and returning the head.
	 * Equivalent to removeFirst.
	 *
	 * @return the element at the head of this deque
	 * @throws NoSuchElementException if this deque is empty
	 */
	E pop();

	/**
	 * Removes the first occurrence of the specified element from this deque, if present.
	 * Equivalent to removeFirstOccurrence.
	 *
	 * @param o the element to remove
	 * @return true if this deque changed as a result of the call
	 * @throws ClassCastException if the class of the element is incompatible with this deque
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 */
	boolean remove(Object o);

	/**
	 * Returns true if this deque contains the specified element, using Objects.equals for comparison.
	 *
	 * @param o the element whose presence is to be tested
	 * @return true if this deque contains the specified element
	 * @throws ClassCastException if the class of the element is incompatible with this deque
	 * @throws NullPointerException if the element is null and this deque does not permit nulls
	 */
	boolean contains(Object o);

	/**
	 * Returns the number of elements in this deque.
	 *
	 * @return the number of elements in this deque
	 */
	int size();

	/**
	 * Returns an iterator over the elements in this deque, from head to tail.
	 *
	 * @return an iterator over the elements in this deque in order
	 */
	Iterator<E> iterator();

	/**
	 * Returns an iterator over the elements in this deque, from tail to head.
	 *
	 * @return an iterator over the elements in this deque in reverse order
	 */
	Iterator<E> descendingIterator();

	/**
	 * Returns a reverse-ordered view of this deque. Changes to the view write through to this deque.
	 *
	 * @return a reverse-ordered view of this deque
	 */
	Deque<E> reversed();
}