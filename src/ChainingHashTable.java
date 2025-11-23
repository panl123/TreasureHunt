import java.util.LinkedList;

/**
 * A hash table implementation using separate chaining with linked lists.
 * Implements the HashTableADT interface.
 * 
 * @author Pan Hongbo
 * @version 1.0, Nov 2025
 */
public class ChainingHashTable<K extends Comparable<K>, V> implements HashTableADT<K, V> {

    private LinkedList<KeyValueEntry<K, V>>[] table;
    private int capacity;
    private int size;

    @SuppressWarnings("unchecked")
    public ChainingHashTable(int capacity) {
        this.capacity = capacity;
        this.table = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
        this.size = 0;
    }

    public ChainingHashTable() {
        this(16); // 默认容量
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    @Override
    public boolean insert(K key, V value) {
        int index = hash(key);
        KeyValueEntry<K, V> entry = new KeyValueEntry<>(key, value);

        // 如果已存在，更新
        for (KeyValueEntry<K, V> e : table[index]) {
            if (e.equals(entry)) {
                table[index].remove(e);
                table[index].add(entry);
                return true;
            }
        }
        table[index].add(entry);
        size++;
        return true;
    }

    @Override
    public V remove(K key) {
        int index = hash(key);
        KeyValueEntry<K, V> dummy = new KeyValueEntry<>(key, null);
        for (KeyValueEntry<K, V> e : table[index]) {
            if (e.equals(dummy)) {
                V val = e.getValue();
                table[index].remove(e);
                size--;
                return val;
            }
        }
        return null;
    }

    @Override
    public V get(K key) {
        int index = hash(key);
        KeyValueEntry<K, V> dummy = new KeyValueEntry<>(key, null);
        for (KeyValueEntry<K, V> e : table[index]) {
            if (e.equals(dummy)) {
                return e.getValue();
            }
        }
        return null;
    }

    @Override
    public boolean contains(K key) {
        return get(key) != null;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void clear() {
        this.table = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
        this.size = 0;
    }
}
