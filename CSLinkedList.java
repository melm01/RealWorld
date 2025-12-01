import java.util.AbstractList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ConcurrentModificationException;
import java.util.Comparator;

public class CSLinkedList<E> extends AbstractList<E> {

  private static final class Node<E> {
    E data;
    Node<E> next;
    Node(E d, Node<E> n) { data = d; next = n; }
  }

  private final Node<E> head;
  private Node<E> tail;
  private int size;
  private int modCount;

  public CSLinkedList() {
    head = new Node<E>(null, null);
    tail = null;
    size = 0;
    modCount = 0;
  }

  public int size() { return size; }

  public boolean isEmpty() { return size == 0; }

  public boolean add(E e) {
    Node<E> newNode = new Node<E>(e, null);
    if (tail == null) {
      head.next = newNode;
      tail = newNode;
    } else {
      tail.next = newNode;
      tail = newNode;
    }
    size++;
    modCount++;
    return true;
  }

  public void add(int index, E e) {
    if (index < 0 || index > size) {
      throw new IndexOutOfBoundsException();
    }
    Node<E> prev = head;
    for (int i = 0; i < index; i++) {
      prev = prev.next;
    }
    Node<E> newNode = new Node<E>(e, prev.next);
    prev.next = newNode;
    if (newNode.next == null) {
      tail = newNode;
    }
    if (size == 0) {
      tail = newNode;
    }
    size++;
    modCount++;
  }

  public E get(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException();
    }
    Node<E> current = head.next;
    for (int i = 0; i < index; i++) {
      current = current.next;
    }
    return current.data;
  }

  public E set(int index, E e) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException();
    }
    Node<E> current = head.next;
    for (int i = 0; i < index; i++) {
      current = current.next;
    }
    E old = current.data;
    current.data = e;
    return old;
  }

  public E remove(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException();
    }
    Node<E> prev = head;
    for (int i = 0; i < index; i++) {
      prev = prev.next;
    }
    Node<E> removed = prev.next;
    prev.next = removed.next;
    if (removed == tail) {
      tail = (prev == head && prev.next == null) ? null : prev;
    }
    size--;
    modCount++;
    return removed.data;
  }

  public int indexOf(Object o) {
    int i = 0;
    for (Node<E> current = head.next; current != null; current = current.next) {
      if (o == null ? current.data == null : o.equals(current.data)) {
        return i;
      }
      i++;
    }
    return -1;
  }

  public void clear() {
    head.next = null;
    tail = null;
    size = 0;
    modCount++;
  }

  public Iterator<E> iterator() {
    return new Itr();
  }

  private class Itr implements Iterator<E> {
    private Node<E> cursor;
    private Node<E> lastRet;
    private Node<E> lastPrev;
    private int expectedMod;

    public Itr() {
      cursor = head.next;
      lastRet = null;
      lastPrev = head;
      expectedMod = modCount;
    }

    public boolean hasNext() { return cursor != null; }

    public E next() {
      checkForComod();
      if (cursor == null) throw new NoSuchElementException();
      lastPrev = (lastRet == null) ? head : lastRet;
      lastRet = cursor;
      cursor = cursor.next;
      return lastRet.data;
    }

    public void remove() {
      checkForComod();
      if (lastRet == null) throw new IllegalStateException();
      lastPrev.next = lastRet.next;
      if (lastRet == tail) {
        tail = (lastPrev == head && lastPrev.next == null) ? null : lastPrev;
      }
      size--;
      modCount++;
      expectedMod++;
      lastRet = null;
    }

    private void checkForComod() {
      if (expectedMod != modCount) throw new ConcurrentModificationException();
    }
  }

  /**
   * LL3 – 
   * @param item element to add
   * @return true if the item was added, false if it was already present
   */
  public boolean addIfAbsent(E item) {
    return indexOf(item) == -1 && add(item);
  }

  /**
   * LL5 – Move an existing item to the front of the list (index 0).
   * If the item is not found, nothing happens.
   */
  public void moveToFront(E item) {
    int idx = indexOf(item);
    if (idx <= 0) { // either not found (-1) or already at front (0)
      return;
    }
    E value = get(idx);
    remove(idx);
    add(0, value);
  }

  /**
   * LL6 – Insert newItem directly after the first occurrence of target.
   * @return true if target was found and newItem inserted, false otherwise
   */
  public boolean addAfter(E target, E newItem) {
    int idx = indexOf(target);
    if (idx == -1) {
      return false;
    }
    add(idx + 1, newItem);
    return true;
  }

  /**
   * LL8 – Insert item so that the list stays sorted according to the
   * provided Comparator.
   */
  public void addInOrder(E item, Comparator<E> cmp) {
    int i = 0;
    for (; i < size(); i++) {
      E current = get(i);
      if (cmp.compare(item, current) <= 0) {
        break;
      }
    }
    add(i, item);
  }

  /**
   * LL9 – Remove only the first occurrence of the given item.
   * @return true if an element was removed, false otherwise
   */
  public boolean removeFirstOccurrence(E item) {
    int idx = indexOf(item);
    if (idx == -1) {
      return false;
    }
    remove(idx);
    return true;
  }

  /**
   * LL10 – Return a shallow copy of this list.
   * The nodes are new, but the element references are the same.
   */
  public CSLinkedList<E> copy() {
    CSLinkedList<E> result = new CSLinkedList<>();
    for (E element : this) {
      result.add(element);
    }
    return result;
  }
}
