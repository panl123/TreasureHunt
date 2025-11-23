import java.util.Iterator;
import java.util.LinkedList;

/**
 * A linked binary search tree implementation of BinarySearchTreeADT.
 * Supports insertion, removal, search, and traversal.
 * 
 * @author Pan Hongbo
 * @version 1.0, Nov 2025
 */
public class LinkedBinarySearchTree<K extends Comparable<K>, V> implements BinarySearchTreeADT<K, V> {

    private class BinaryNode {
        K key;
        V value;
        BinaryNode left, right;

        BinaryNode(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private BinaryNode root;
    private int size;

    public LinkedBinarySearchTree() {
        root = null;
        size = 0;
    }

    @Override
    public void insert(K key, V value) {
        root = insertRec(root, key, value);
    }

    private BinaryNode insertRec(BinaryNode node, K key, V value) {
        if (node == null) {
            size++;
            return new BinaryNode(key, value);
        }
        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.left = insertRec(node.left, key, value);
        } else if (cmp > 0) {
            node.right = insertRec(node.right, key, value);
        } else {
            node.value = value; // update existing
        }
        return node;
    }

    @Override
    public void remove(K key) {
        root = removeRec(root, key);
    }

    private BinaryNode removeRec(BinaryNode node, K key) {
        if (node == null) return null;
        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.left = removeRec(node.left, key);
        } else if (cmp > 0) {
            node.right = removeRec(node.right, key);
        } else {
            size--;
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            BinaryNode min = findMinNode(node.right);
            node.key = min.key;
            node.value = min.value;
            node.right = removeRec(node.right, min.key);
        }
        return node;
    }

    @Override
    public boolean contains(K key) {
        return find(key) != null;
    }

    @Override
    public V find(K key) {
        BinaryNode node = root;
        while (node != null) {
            int cmp = key.compareTo(node.key);
            if (cmp < 0) node = node.left;
            else if (cmp > 0) node = node.right;
            else return node.value;
        }
        return null;
    }

    @Override
    public V findMin() {
        if (root == null) return null;
        return findMinNode(root).value;
    }

    private BinaryNode findMinNode(BinaryNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    @Override
    public V findMax() {
        if (root == null) return null;
        BinaryNode node = root;
        while (node.right != null) node = node.right;
        return node.value;
    }

    @Override
    public Iterator<V> inorderIterator() {
        LinkedList<V> list = new LinkedList<>();
        inorder(root, list);
        return list.iterator();
    }

    private void inorder(BinaryNode node, LinkedList<V> list) {
        if (node == null) return;
        inorder(node.left, list);
        list.add(node.value);
        inorder(node.right, list);
    }

    @Override
    public Iterator<V> preorderIterator() {
        LinkedList<V> list = new LinkedList<>();
        preorder(root, list);
        return list.iterator();
    }

    private void preorder(BinaryNode node, LinkedList<V> list) {
        if (node == null) return;
        list.add(node.value);
        preorder(node.left, list);
        preorder(node.right, list);
    }

    @Override
    public Iterator<V> postorderIterator() {
        LinkedList<V> list = new LinkedList<>();
        postorder(root, list);
        return list.iterator();
    }

    private void postorder(BinaryNode node, LinkedList<V> list) {
        if (node == null) return;
        postorder(node.left, list);
        postorder(node.right, list);
        list.add(node.value);
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public Iterator<V> iterator() {
        return inorderIterator(); // default is inorder
    }
}
