
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class LinkedLists<T> implements Collection<T> {
    Node<T> head;
    Node<T> tail;
    int nodeCount = 0;
    int modCount = 0;

    // ==================================================NodeClass====================================================
    public class Node<T> {
        T data;
        Node<T> previousNode;
        Node<T> nextNode;

        Node(T data) {
            this.data = data;
        }

        public String toString() {
            return String.valueOf(data);
        }

        T getData() {
            return data;
        }

        T replace(T data) {
            T temp = this.data;
            this.data = data;
            return temp;
        }
    }

    // ============================================IteratorClass==========================================================================
    public class Iterators<T> implements Iterator<T> {

        Node<T> traverser;
        int expectedModCount = modCount;

        Iterators(Node<T> data) {
            traverser = data;
        }

        @Override
        public boolean hasNext() {
            return traverser != null;
        }

        @Override
        public T next() {
            if (expectedModCount != modCount) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Node<T> temp;
            if (hasNext()) {
                temp = traverser;
                traverser = traverser.nextNode;
            } else {
                temp = null;
            }
            return temp.data;
        }
    }

    public Iterator<T> iterator() {
        return new Iterators(head);
    }

    // =============================================================DescendingIterator======================================================
    private class DescendingIterators<T> implements Iterator<T> {
        Node<T> traverser;
        int expectedModCount = modCount;

        DescendingIterators(Node<T> data) {
            traverser = data;
        }

        @Override
        public boolean hasNext() {
            return traverser != null;
        }

        @Override
        public T next() {
            if (expectedModCount != modCount) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Node<T> temp;
            if (hasNext()) {
                temp = traverser;
                traverser = traverser.previousNode;
            } else {
                temp = null;
            }
            return temp.data;
        }
    }

    public Iterator<T> descendingIterator() {
        return new DescendingIterators(tail);
    }

    // ================================================================ListIterator=======================================================
    private class ListIterators implements ListIterator<T> {
        Node<T> lastReturnNode;
        Node<T> traverser;
        int index;
        int expectedModCount = modCount;

        ListIterators(int index) {
            this.traverser = (Node<T>) getNode(index);
            this.index = index;
        }

        @Override
        public boolean hasNext() {
            return index < size();
        }

        @Override
        public boolean hasPrevious() {
            return index > 0;
        }

        @Override
        public T next() {
            if (expectedModCount != modCount) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturnNode = traverser;
            traverser = traverser.nextNode;
            index++;
            return lastReturnNode.data;
        }

        @Override
        public T previous() {
            if (expectedModCount != modCount) {
                throw new ConcurrentModificationException();
            }
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            if (traverser == null) {
                traverser = (Node<T>) tail;
            } else {
                traverser = traverser.previousNode;
            }
            lastReturnNode = traverser;
            index--;
            return lastReturnNode.getData();
        }

        @Override
        public int nextIndex() {
            return index;
        }

        @Override
        public int previousIndex() {
            return index - 1;
        }

        @Override
        public void remove() {
            LinkedLists.this.remove(index);
        }

        @Override
        public void set(T e) {
            LinkedLists.this.set(index, e);
        }

        @Override
        public void add(T e) {
            LinkedLists.this.add(index, e);
        }
    }

    public ListIterator<T> listIterator() {
        return new ListIterators(0);
    }

    // ===================================AddMethods============================================

    // addFirst(T data)
    public void addFirst(T data) {
        if (nodeCount == 0) {
            Node<T> tempHead = head;
            head = new Node(data);
            tail = head;
        } else {
            Node<T> tempHead = head;
            Node<T> nextNode = head.nextNode;
            head = new Node(data);
            head.nextNode = tempHead;
            tempHead.previousNode = head;
        }
        nodeCount++;
        modCount++;
    }

    // addLast(T data)
    public void addLast(T data) {
        if (nodeCount == 0) {
            addFirst(data);
        } else {
            Node<T> tempTail = tail;
            tail = new Node(data);
            tail.previousNode = tempTail;
            tempTail.nextNode = tail;
            nodeCount++;
            modCount++;
        }
    }

    // add(T data)
    public boolean add(T data) {
        if (nodeCount == 0) {
            addFirst(data);
        } else {
            addLast(data);
        }
        return true;
    }

    // add(int index,T data)
    public void add(int index, T e) {
        if (index < 0 || index > nodeCount) {
            throw (new IndexOutOfBoundsException("The index is out of range!"));
        } else if (index == 0) {
            addFirst(e);
        } else if (index == nodeCount) {
            addLast(e);
        } else {
            Node<T> n = new Node(e);
            Node<T> frontNode = getNode(index - 1);
            Node<T> backNode = getNode(index);

            frontNode.nextNode = n;
            n.nextNode = backNode;
            n.previousNode = frontNode;
            backNode.previousNode = n;
            nodeCount++;
            modCount++;
        }
    }

    // addAll(<? extends T> )
    public boolean addAll(Collection dataList) {
        Iterator<?> list = dataList.iterator();
        while (list.hasNext()) {
            add((T) list.next());
        }
        return true;
    }

    // addAll(int index,Collection<? extends T> dataList)
    @SuppressWarnings("unchecked")
    public boolean addAll(int index, Collection<? extends T> dataList) {
        if (index < 0 || index > nodeCount) {
            throw (new IndexOutOfBoundsException("The index is out of range!"));
        } else {
            Iterator<?> list = (Iterator<?>) dataList.iterator();
            while (list.hasNext()) {
                add(index, (T) list.next());
                index++;
            }
        }
        return true;
    }

    // offer(T data)
    boolean offer(T data) {
        addLast(data);
        return true;
    }

    // offerFirst(T data)
    boolean offerFirst(T data) {
        addFirst(data);
        return true;
    }

    // offerLast(T data)
    boolean offerLast(T data) {
        addLast(data);
        return true;
    }

    // =====================================GetMethods========================================

    // getFirst()()
    public T getFirst() {
        if (nodeCount == 0) {
            throw new NoSuchElementException();
        }
        return head.getData();
    }

    // getLast()
    public T getLast() {
        if (nodeCount == 0) {
            throw new NoSuchElementException();
        }
        return tail.getData();
    }

    // element()
    public T element() {
        return getFirst();
    }

    // get(int index)
    public T get(int index) {
        Node<T> tempHead = head;
        if (index < 0 || index > nodeCount) {
            throw (new IndexOutOfBoundsException("The index is out of range!"));
        } else if (index == 0) {
            return getFirst();
        } else if (index == nodeCount - 1) {
            return getLast();
        } else {
            tempHead = head.nextNode;
            for (int i = 1; i < nodeCount - 1; i++) {
                if (index == i) {
                    break;
                }
                tempHead = tempHead.nextNode;
            }
            return (T) tempHead.getData();
        }
    }

    // peek()
    T peek() {
        return getFirst();
    }

    // peekFirst()
    T peekFirst() {
        return getFirst();
    }

    // peekLast()
    T peekLast() {
        return getLast();
    }

    // poll()
    T poll() {
        return remove();
    }

    // pollFirst(){
    T pollFirst() {
        return removeFirst();
    }

    // pollLast()
    T pollLast() {
        return removeLast();
    }

    // ================================Stack=============================================
    // pop()
    T pop() {
        return removeLast();
    }

    // push(E e)
    void push(T data) {
        add(data);
    }

    // =============================Helpers===================================================

    // Get Node
    private Node<T> getNode(int index) {
        Node<T> tempHead = head;
        if (index < 0 || index > nodeCount) {
            throw (new IndexOutOfBoundsException("The index is out of range!"));
        } else if (index == 0) {
            return getFirstNode();
        } else if (index == nodeCount - 1) {
            return getLastNode();
        } else {
            tempHead = head.nextNode;
            for (int i = 1; i < nodeCount - 1; i++) {
                if (index == i) {
                    break;
                }
                tempHead = tempHead.nextNode;
            }
            return tempHead;
        }
    }

    // Get Last Node
    private Node<T> getLastNode() {
        return tail;
    }

    // Get First Node
    private Node<T> getFirstNode() {
        return head;
    }

    // ======================================SIZE=======================================
    public int size() {
        return nodeCount;
    }

    // ======================================Contains============================
    // contains(Object o)
    @SuppressWarnings("unchecked")
    public boolean contains(Object o) {
        @SuppressWarnings("rawtypes")
        Iterator<T> itr = new Iterators(head);

        while (itr.hasNext()) {
            T obj = itr.next();
            if (obj != null) {
                if (obj.equals(o)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    // ===============================GetIndex==================================================

    // indexOf(Object o)
    int indexOf(Object o) {
        if (o != null) {
            Node<T> tempHead = head;
            for (int i = 0; i < nodeCount; i++) {
                if (o.equals(tempHead.getData())) {
                    return i;
                }
                tempHead = tempHead.nextNode;
            }
        } else {
            Node<T> tempHead = head;
            for (int i = 0; i < nodeCount; i++) {
                if (o == tempHead.getData()) {
                    return i;
                }
                tempHead = tempHead.nextNode;
            }
        }
        return -1;
    }

    // lastIndexOf(Object o)
    int lastIndexOf(Object o) {
        if (o != null) {
            Node<T> tempTail = tail;
            for (int i = nodeCount - 1; i >= 0; i--) {
                if (o.equals(tempTail.getData())) {
                    return i;
                }
                tempTail = tempTail.previousNode;
            }
        } else {
            Node<T> tempTail = tail;
            for (int i = nodeCount - 1; i >= 0; i--) {
                if (o == tempTail.getData()) {
                    return i;
                }
                tempTail = tempTail.previousNode;
            }
        }
        return -1;
    }

    // ====================================RemoveMethods============================

    // clear()
    public void clear() {
        if (size() == 0) {

        } else {
            Node temp = head;
            while (head.nextNode != null) {
                temp = head;
                temp = null;
                head = head.nextNode;
            }
            head = tail = null;
            nodeCount = 0;
            modCount++;
        }
    }

    // remove()
    public T remove() {
        T data = head.getData();
        head.previousNode = null;
        head = head.nextNode;
        nodeCount--;
        modCount++;
        return data;
    }

    // remove(int index)addForLtr
    public T remove(int index) {
        T data = null;
        if (index < 0 || index > nodeCount) {
            throw (new IndexOutOfBoundsException("The index is out of range!"));
        } else if (index == 0) {
            return remove();
        } else if (index == nodeCount - 1) {
            data = tail.getData();
            tail = tail.previousNode;
            tail.nextNode = null;
            nodeCount--;
            modCount++;
        } else {
            Node<T> removeNode = getNode(index);
            data = (T) removeNode.getData();
            removeNode.previousNode.nextNode = removeNode.nextNode;
            removeNode.nextNode.previousNode = removeNode.previousNode;
            nodeCount--;
            modCount++;
        }
        return data;
    }

    // remove(Object o)
    public boolean remove(Object o) {
        if (nodeCount == 0) {
            throw new NoSuchElementException("No element to remove");
        }
        return removeFirstOccurrence(o);
    }

    // removeFirst()
    public T removeFirst() {
        if (nodeCount == 0) {
            throw new NoSuchElementException("No element to remove");
        }
        return remove();
    }

    // removeFirstOccurrence(Object o)
    public boolean removeFirstOccurrence(Object o) {
        if (nodeCount == 0) {
            throw new NoSuchElementException("No element to remove");
        }
        Iterator<T> list = new Iterators(head);
        while (list.hasNext()) {
            T obj = list.next();
            if (obj != null) {
                if (obj.equals(o)) {
                    remove(indexOf(o));
                    return true;
                }
            } else {
                remove(indexOf(o));
                return true;
            }
        }
        return false;
    }

    // removeLast()
    public T removeLast() {
        if (nodeCount == 0) {
            throw new NoSuchElementException("No element to remove");
        }
        T data = tail.getData();
        tail = tail.previousNode;
        tail.nextNode = null;
        nodeCount--;
        modCount++;
        return data;
    }

    // removeLastOccurrence(Object o)
    public boolean removeLastOccurrence(Object o) {
        if (nodeCount == 0) {
            throw new NoSuchElementException("No element to remove");
        }
        Iterator<T> list = new DescendingIterators(tail);
        while (list.hasNext()) {
            T obj = list.next();
            if (obj != null) {
                if (obj.equals(o)) {
                    remove(lastIndexOf(o));
                    return true;
                }
            } else {
                remove(lastIndexOf(o));
                return true;
            }
        }
        return false;
    }

    // =========================================================Set==============================

    // Set
    T set(int index, T data) {
        if (index < 0 || index > nodeCount) {
            throw (new IndexOutOfBoundsException("The index is out of range!"));
        } else {
            Node<T> preNode = getNode(index);
            return preNode.replace(data);
        }
    }

    // ============================================ReturnArray======================================
    // toArray()
    public Object[] toArray() {
        Object array[] = new Object[nodeCount];
        Iterator<T> list = new Iterators(head);
        for (int i = 0; i < nodeCount; i++) {
            array[i] = (T) list.next();
        }
        return array;
    }

    public <T> T[] toArray(T[] arr) {
        if (arr.length < size()) {
            arr = (T[]) Array.newInstance(arr.getClass().componentType(), size());
        }
        Iterator<T> list = new Iterators(head);
        for (int i = 0; i < arr.length; i++) {
            if (list.hasNext()) {
                arr[i] = (T) list.next();
            } else {
                break;
            }
        }
        return (T[]) arr;
    }

    @Override
    public boolean isEmpty() {
        return size() < 1;
    }

    // ==========================================Balance============================================

    @Override
    public boolean containsAll(Collection<?> c) {
        Iterator itr = c.iterator();
        while (itr.hasNext()) {
            if (!contains(itr.next())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        Iterator itr = c.iterator();
        while (itr.hasNext()) {
            remove(itr.next());
        }
        return true;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        Iterator itr = new Iterators(head);
        boolean isOneRemove = false;
        while (itr.hasNext()) {
            T data = (T) itr.next();
            if (!c.contains(data)) {
                remove(data);
                isOneRemove = true;
            }
        }
        return isOneRemove;
    }

}
