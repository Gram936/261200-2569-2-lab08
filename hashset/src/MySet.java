import java.util.Collection;
import java.util.Set;
import java.util.HashMap;
import java.util.Iterator;

public class MySet<E> implements Set<E> {

    private HashMap<E, Boolean> map;

    public MySet() {
        map = new HashMap<>();
    }

    @Override
    public boolean add(E e) {
        if (map.containsKey(e)) {
            return false;
        }
        map.put(e, true);
        return true;
    }

    @Override
    public boolean contains(Object o) {
        return map.containsKey(o);
    }

    @Override
    public boolean remove(Object o) {
        if (map.containsKey(o)) {
            map.remove(o);
            return true;
        }
        return false;
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return map.keySet().toArray(a);
    }

    @Override
    public Object[] toArray() {
        return map.keySet().toArray();
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object item : c) {
            if (!map.containsKey(item)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean changed = false;
        for (E item : c) {
            if (add(item)) {
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean changed = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E item = it.next();
            if (!c.contains(item)) {
                it.remove();
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean changed = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E item = it.next();
            if (c.contains(item)) {
                it.remove();
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Set<?> other)) return false;
        if (this.size() != other.size()) return false;
        return this.containsAll(other);
    }

    @Override
    public int hashCode() {
        int totalHash = 0;

        for (E element : map.keySet()) {
            if (element != null) {
                totalHash = totalHash + element.hashCode();
            }
        }

        return totalHash;
    }

    @Override
    public String toString() {
        return map.keySet().toString();
    }
}
