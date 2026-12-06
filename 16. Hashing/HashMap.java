
import java.util.*;

public class HashMap {

    static class HM<K, V> {

        class Node {

            K key;
            V val;

            Node(K key, V val) {
                this.key = key;
                this.val = val;
            }
        }
        private int n;
        private int N;
        private LinkedList<Node> array[];

        @SuppressWarnings("unchecked")
        HM() {
            n = 4;
            N = 0;
            array = new LinkedList[n];
            for (int i = 0; i < n; i++) {
                array[i] = new LinkedList<>();
            }
        }

        int hash(K key) {
            int hc = key.hashCode();
            hc = Math.abs(hc);
            return hc % n;
        }

        int SearchInLL(K key, int idx) {
            LinkedList<Node> ll = array[idx];
            for (int i = 0; i < ll.size(); i++) {
                if (ll.get(i).key.equals(key)) {
                    return i;
                }
            }
            return -1;
        }

        void put(K key, V val) {
            int idx = hash(key);
            int k = SearchInLL(key, idx);
            if (k == -1) {
                array[idx].add(new Node(key, val)); 
            }else {
                array[idx].set(k, new Node(key, val));
                return;
            }

            N++;
            if (N / n > 2.0) {
                rehash();
            }
        }

        @SuppressWarnings("unchecked")
        void rehash() {
            LinkedList<Node>[] old = array;
            n = n * 2;
            N = 0;
            array = new LinkedList[n];
            for (int i = 0; i < n; i++) {
                array[i] = new LinkedList<>();
            }
            for (int i = 0; i < old.length; i++) {
                LinkedList<Node> ll = old[i];
                for (int j = 0; j < ll.size(); j++) {
                    Node node = ll.get(j);
                    put(node.key, node.val);
                }
            }
        }

        void print() {
            for (int i = 0; i < array.length; i++) {
                System.out.println("Index: " + i);
                LinkedList<Node> ll = array[i];
                for (int j = 0; j < ll.size(); j++) {
                    System.out.println("Node: " + j + "\n");
                    System.out.println("Key: " + ll.get(j).key + ", Value: " + ll.get(j).val + "\n");
                }
            }
        }

        boolean containsKey(K key) {
            int idx = hash(key);
            int k = SearchInLL(key, idx);
            if (k == -1) {
                System.out.println("Element not found");
                return false;
            }
            return true;
        }

        V remove(K key) {
            int idx = hash(key);
            int k = SearchInLL(key, idx);
            if (k == -1) {
                System.out.println("Element not found");
                return null;
            }
            V v = array[idx].get(k).val;
            array[idx].remove(k);
            N--;
            return v;
        }

        V get(K key) {
            int idx = hash(key);
            int k = SearchInLL(key, idx);
            if (k == -1) {
                System.out.println("Element not found");
                return null;
            }
            V v = array[idx].get(k).val;
            return v;
        }
    }

    static void check(String test, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + test);
        } else {
            System.out.println("[FAIL] " + test);
            throw new AssertionError(test);
        }
    }

    public static void main(String args[]) {

        HM<String, Integer> hm = new HM<>();

        // TEST 1: Basic insertion
        System.out.println("\n===== TEST 1: INSERTION =====");

        hm.put("India", 100);
        hm.put("USA", 200);
        hm.put("China", 300);
        hm.put("Japan", 400);
        hm.put("Germany", 500);
        hm.put("France", 600);
        hm.put("Brazil", 700);
        hm.put("Australia", 800);

        check("8 elements inserted", hm.N == 8);
        check("India inserted", hm.containsKey("India"));
        check("Australia inserted", hm.containsKey("Australia"));

        hm.print();

        // TEST 2: Get operation
        System.out.println("\n===== TEST 2: GET =====");

        check("Get India", hm.get("India") == 100);
        check("Get USA", hm.get("USA") == 200);
        check("Get China", hm.get("China") == 300);
        check("Get Japan", hm.get("Japan") == 400);
        check("Get missing key", hm.get("Russia") == null);

        // TEST 3: Update existing key
        System.out.println("\n===== TEST 3: UPDATE =====");

        hm.put("India", 999);

        check("India value updated", hm.get("India") == 999);
        check("Size unchanged after update", hm.N == 8);

        // TEST 4: Collision handling
        System.out.println("\n===== TEST 4: COLLISION =====");

        HM<String, Integer> hm2 = new HM<>();

        // "Aa" and "BB" have the same hashCode in Java.
        hm2.put("Aa", 10);
        hm2.put("BB", 20);
        hm2.put("CC", 30);

        check("Aa and BB have same hashCode",
                "Aa".hashCode() == "BB".hashCode());

        check("Aa stored correctly", hm2.get("Aa") == 10);
        check("BB stored correctly", hm2.get("BB") == 20);
        check("CC stored correctly", hm2.get("CC") == 30);

        hm2.print();

        // TEST 5: Remove operation
        System.out.println("\n===== TEST 5: REMOVE =====");

        check("Remove India", hm.remove("India") == 999);
        check("India no longer exists", !hm.containsKey("India"));
        check("Size decreased", hm.N == 7);

        check("Remove nonexistent key", hm.remove("Russia") == null);
        check("Size unchanged after invalid removal", hm.N == 7);

        // TEST 6: Rehashing
        System.out.println("\n===== TEST 6: REHASHING =====");

        HM<Integer, Integer> hm3 = new HM<>();

        for (int i = 1; i <= 30; i++) {
            hm3.put(i, i * 100);
        }

        check("30 elements inserted", hm3.N == 30);
        check("Rehashing occurred", hm3.n > 4);

        boolean allPresent = true;

        for (int i = 1; i <= 30; i++) {
            if (!hm3.containsKey(i) || hm3.get(i) != i * 100) {
                allPresent = false;
                break;
            }
        }

        check("All elements preserved after rehashing", allPresent);

        hm3.print();

        // TEST 7: Update after rehashing
        System.out.println("\n===== TEST 7: UPDATE AFTER REHASH =====");

        hm3.put(15, 9999);

        check("Value updated after rehash", hm3.get(15) == 9999);
        check("Size unchanged", hm3.N == 30);

        // TEST 8: Remove multiple elements
        System.out.println("\n===== TEST 8: MULTIPLE REMOVALS =====");

        for (int i = 1; i <= 10; i++) {
            hm3.remove(i);
        }

        check("10 elements removed", hm3.N == 20);
        check("Key 5 removed", !hm3.containsKey(5));
        check("Key 15 still exists", hm3.containsKey(15));
        check("Key 30 still exists", hm3.containsKey(30));

        // TEST 9: Empty HashMap
        System.out.println("\n===== TEST 9: EMPTY HASHMAP =====");

        HM<String, Integer> hm4 = new HM<>();

        check("Initially empty", hm4.N == 0);
        check("Empty map get", hm4.get("India") == null);
        check("Empty map remove", hm4.remove("India") == null);
        check("Empty map containsKey", !hm4.containsKey("India"));

        hm4.print();

        // TEST 10: Reinsert removed key
        System.out.println("\n===== TEST 10: REINSERTION =====");

        hm.put("India", 5000);

        check("Reinsert removed key", hm.get("India") == 5000);
        check("Size increased correctly", hm.N == 8);

        System.out.println("\n===== ALL TESTS COMPLETED =====");
    }

}
