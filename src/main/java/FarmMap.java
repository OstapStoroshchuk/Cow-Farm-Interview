public class FarmMap<K, V> {

    private Node<K, V>[] nodeTable;

    public FarmMap(int size) {
        this.nodeTable = (Node<K, V>[]) new Node[size];
    }

    public boolean add(K key, V value) {
        int index = Math.abs(key.hashCode()) % nodeTable.length;

        Node<K, V> currentNode = nodeTable[index];

        if (currentNode != null) {
            do {
                if (key.hashCode() == currentNode.key.hashCode()) { // maybe equals
                    if (key.equals(currentNode.key)) { // the same key
                        currentNode.value = value;
                        return true;
                    }
                }
            } while (currentNode.next != null);
            currentNode.next = new Node<>(key, value, currentNode, null); // add to the end
            return true;
        } else {
            nodeTable[index] = new Node<>(key, value);
            return true;
        }
    }


    public boolean remove(K key) {
        int index = Math.abs(key.hashCode()) % nodeTable.length;
        Node<K, V> currentNode = nodeTable[index];
        if (currentNode != null) {
            do {
                if (key.hashCode() == currentNode.key.hashCode()) { // maybe equals
                    if (key.equals(currentNode.key)) { // the same key
                        Node<K, V> previous = currentNode.previous;
                        Node<K, V> next = currentNode.next;
                        if (next != null) {
                            next.previous = previous;
                        }
                        if (previous != null) {
                            previous.next = next;
                        }
                        nodeTable[index] = null;
                        return true;
                    }
                }
                currentNode = currentNode.next;
            } while (currentNode.next != null);


        }
        // we don't found any element by id
        return false;
    }


    public void print() {
        System.out.print("Your farm info:\n");
        for (Node<K, V> kvNode : nodeTable) {
            if (kvNode != null) {
                do {
                    System.out.printf("Key %s. Value %s.\n", kvNode.key, kvNode.value);
                    kvNode = kvNode.next;
                } while (kvNode != null);
            }
        }
    }


    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> previous;
        Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
            this.previous = null;
        }

        public Node(K key, V value, Node<K, V> previous, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.previous = previous;
            this.next = next;
        }
    }

}
