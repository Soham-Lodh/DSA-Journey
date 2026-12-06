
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
			return Math.floorMod(Objects.hashCode(key), n);
		}

		int SearchInLL(K key, int idx) {
			LinkedList<Node> ll = array[idx];
			for (int i = 0; i < ll.size(); i++) {
				if (Objects.equals(ll.get(i).key, key)) {
					return i;
				}
			}
			return -1;
		}
        int size() {
            return N;
        }
		void put(K key, V val) {
			int idx = hash(key);
			int k = SearchInLL(key, idx);
			if (k == -1) {
				array[idx].add(new Node(key, val));
			} else {
				array[idx].set(k, new Node(key, val));
				return;
			}

			N++;
			if ((double)N / n > 2.0) {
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
		ArrayList<K> keySet() {
			ArrayList<K> list=new ArrayList<>();
			for(int i=0; i<array.length; i++) {
				LinkedList<Node> ll=array[i];
				for(int j=0; j<ll.size(); j++)list.add(ll.get(j).key);
			}
			return list;
		}
		boolean isEmpty() {
			return N==0;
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

		// TEST 1: BASIC INSERTION

		System.out.println("\n===== TEST 1: INSERTION =====");

		HM<String, Integer> hm = new HM<>();

		hm.put("India", 100);
		hm.put("USA", 200);
		hm.put("China", 300);
		hm.put("Japan", 400);
		hm.put("Germany", 500);
		hm.put("France", 600);
		hm.put("Brazil", 700);
		hm.put("Australia", 800);

		check("8 elements inserted", hm.size() == 8);
		check("India inserted", hm.containsKey("India"));
		check("Australia inserted", hm.containsKey("Australia"));
		check("Map is not empty", !hm.isEmpty());

		hm.print();


		// TEST 2: GET

		System.out.println("\n===== TEST 2: GET =====");

		check("Get India", Objects.equals(hm.get("India"), 100));
		check("Get USA", Objects.equals(hm.get("USA"), 200));
		check("Get China", Objects.equals(hm.get("China"), 300));
		check("Get Japan", Objects.equals(hm.get("Japan"), 400));
		check("Get missing key", hm.get("Russia") == null);


		// TEST 3: UPDATE EXISTING KEY

		System.out.println("\n===== TEST 3: UPDATE =====");

		hm.put("India", 999);

		check("India updated", Objects.equals(hm.get("India"), 999));
		check("Size unchanged after update", hm.size() == 8);


		// TEST 4: COLLISION HANDLING

		System.out.println("\n===== TEST 4: COLLISIONS =====");

		HM<String, Integer> hm2 = new HM<>();

		hm2.put("Aa", 10);
		hm2.put("BB", 20);
		hm2.put("CC", 30);

		check("Aa and BB have same hashCode",
		      "Aa".hashCode() == "BB".hashCode());

		check("Aa retrieved correctly", Objects.equals(hm2.get("Aa"), 10));
		check("BB retrieved correctly", Objects.equals(hm2.get("BB"), 20));
		check("CC retrieved correctly", Objects.equals(hm2.get("CC"), 30));

		check("Collision map size", hm2.size() == 3);


		// TEST 5: REMOVAL

		System.out.println("\n===== TEST 5: REMOVE =====");

		check("Remove India", Objects.equals(hm.remove("India"), 999));
		check("India no longer exists", !hm.containsKey("India"));
		check("Size decreased", hm.size() == 7);

		check("Remove nonexistent key", hm.remove("Russia") == null);
		check("Size unchanged after invalid removal", hm.size() == 7);


		// TEST 6: REHASHING

		System.out.println("\n===== TEST 6: REHASHING =====");

		HM<Integer, Integer> hm3 = new HM<>();

		for (int i = 1; i <= 30; i++) {
			hm3.put(i, i * 100);
		}

		check("30 elements inserted", hm3.size() == 30);
		check("Rehashing occurred", hm3.n > 4);

		boolean allPresent = true;

		for (int i = 1; i <= 30; i++) {
			if (!hm3.containsKey(i) ||
			        !Objects.equals(hm3.get(i), i * 100)) {
				allPresent = false;
				break;
			}
		}

		check("All elements preserved after rehash", allPresent);


		// TEST 7: MULTIPLE REHASHING

		System.out.println("\n===== TEST 7: MULTIPLE REHASHING =====");

		HM<Integer, Integer> hm4 = new HM<>();

		for (int i = 0; i < 1000; i++) {
			hm4.put(i, i + 500);
		}

		check("1000 elements inserted", hm4.size() == 1000);
		check("Multiple rehashes occurred", hm4.n > 32);

		boolean all1000 = true;

		for (int i = 0; i < 1000; i++) {
			if (!Objects.equals(hm4.get(i), i + 500)) {
				all1000 = false;
				break;
			}
		}

		check("All 1000 elements preserved", all1000);


		// TEST 8: UPDATE AFTER REHASH

		System.out.println("\n===== TEST 8: UPDATE AFTER REHASH =====");

		hm3.put(15, 9999);

		check("Update after rehash", Objects.equals(hm3.get(15), 9999));
		check("Size unchanged", hm3.size() == 30);


		// TEST 9: MULTIPLE REMOVALS

		System.out.println("\n===== TEST 9: MULTIPLE REMOVALS =====");

		for (int i = 1; i <= 10; i++) {
			hm3.remove(i);
		}

		check("10 elements removed", hm3.size() == 20);
		check("Key 5 removed", !hm3.containsKey(5));
		check("Key 15 exists", hm3.containsKey(15));
		check("Key 30 exists", hm3.containsKey(30));


		// TEST 10: KEYSET

		System.out.println("\n===== TEST 10: KEYSET =====");

		HM<String, Integer> hm5 = new HM<>();

		hm5.put("A", 1);
		hm5.put("B", 2);
		hm5.put("C", 3);
		hm5.put("D", 4);

		ArrayList<String> keys = hm5.keySet();

		check("KeySet size", keys.size() == 4);
		check("KeySet contains A", keys.contains("A"));
		check("KeySet contains B", keys.contains("B"));
		check("KeySet contains C", keys.contains("C"));
		check("KeySet contains D", keys.contains("D"));


		// TEST 11: EMPTY HASHMAP

		System.out.println("\n===== TEST 11: EMPTY HASHMAP =====");

		HM<String, Integer> hm6 = new HM<>();

		check("Initially empty", hm6.isEmpty());
		check("Initially size zero", hm6.size() == 0);
		check("Get from empty map", hm6.get("India") == null);
		check("Remove from empty map", hm6.remove("India") == null);
		check("Contains key in empty map", !hm6.containsKey("India"));


		// TEST 12: REINSERTION

		System.out.println("\n===== TEST 12: REINSERTION =====");

		hm.put("India", 5000);

		check("Reinsert removed key", Objects.equals(hm.get("India"), 5000));
		check("Size increased correctly", hm.size() == 8);


		// TEST 13: NULL KEY

		System.out.println("\n===== TEST 13: NULL KEY =====");

		HM<String, Integer> hm7 = new HM<>();

		hm7.put(null, 100);

		check("Null key inserted", hm7.containsKey(null));
		check("Null key retrieved", Objects.equals(hm7.get(null), 100));
		check("Null key size", hm7.size() == 1);

		hm7.put(null, 200);

		check("Null key updated", Objects.equals(hm7.get(null), 200));
		check("Null key update doesn't increase size", hm7.size() == 1);

		check("Null key removed", Objects.equals(hm7.remove(null), 200));
		check("Null key no longer exists", !hm7.containsKey(null));


		// TEST 14: NULL VALUE

		System.out.println("\n===== TEST 14: NULL VALUE =====");

		HM<String, Integer> hm8 = new HM<>();

		hm8.put("A", null);

		check("Null value key exists", hm8.containsKey("A"));
		check("Null value retrieved", hm8.get("A") == null);
		check("Null value insertion increases size", hm8.size() == 1);

		hm8.put("A", 100);

		check("Null value replaced", Objects.equals(hm8.get("A"), 100));
		check("Size unchanged after replacing null", hm8.size() == 1);


		// TEST 15: NULL KEY AND NULL VALUE

		System.out.println("\n===== TEST 15: NULL KEY AND VALUE =====");

		hm8.put(null, null);

		check("Null key with null value exists", hm8.containsKey(null));
		check("Null value correctly retrieved", hm8.get(null) == null);
		check("Both entries exist", hm8.size() == 2);


		// TEST 16: NEGATIVE HASH CODE

		System.out.println("\n===== TEST 16: NEGATIVE HASHCODE =====");

		HM<String, Integer> hm9 = new HM<>();

		String special = "polygenelubricants";

		check("Special string has MIN_VALUE hashCode",
		      special.hashCode() == Integer.MIN_VALUE);

		hm9.put(special, 999);

		check("Negative hashCode key inserted", hm9.containsKey(special));
		check("Negative hashCode key retrieved",
		      Objects.equals(hm9.get(special), 999));


		// TEST 17: REMOVE ALL ELEMENTS

		System.out.println("\n===== TEST 17: REMOVE ALL =====");

		HM<Integer, Integer> hm10 = new HM<>();

		for (int i = 1; i <= 10; i++) {
			hm10.put(i, i * 10);
		}

		for (int i = 1; i <= 10; i++) {
			hm10.remove(i);
		}

		check("All elements removed", hm10.size() == 0);
		check("Map is empty", hm10.isEmpty());
		check("KeySet is empty", hm10.keySet().isEmpty());


		// TEST 18: REUSE AFTER EMPTYING

		System.out.println("\n===== TEST 18: REUSE EMPTY MAP =====");

		hm10.put(100, 500);
		hm10.put(200, 600);

		check("Insertion after emptying", hm10.size() == 2);
		check("Retrieve after emptying",
		      Objects.equals(hm10.get(100), 500));
		check("Map no longer empty", !hm10.isEmpty());


		// TEST 19: DUPLICATE INSERTIONS

		System.out.println("\n===== TEST 19: DUPLICATE INSERTIONS =====");

		HM<Integer, Integer> hm11 = new HM<>();

		hm11.put(1, 10);
		hm11.put(1, 20);
		hm11.put(1, 30);
		hm11.put(1, 40);

		check("Only one key exists", hm11.size() == 1);
		check("Latest value retained", Objects.equals(hm11.get(1), 40));


		// TEST 20: HEAVY COLLISIONS

		System.out.println("\n===== TEST 20: HEAVY COLLISIONS =====");

		HM<String, Integer> hm12 = new HM<>();

		for (int i = 0; i < 100; i++) {
			hm12.put("Aa" + i, i);
		}

		check("100 collision-test entries inserted", hm12.size() == 100);

		boolean collisionCheck = true;

		for (int i = 0; i < 100; i++) {
			if (!Objects.equals(hm12.get("Aa" + i), i)) {
				collisionCheck = false;
				break;
			}
		}

		check("All collision-test entries retrieved", collisionCheck);


		// TEST 21: KEYSET AFTER REMOVAL

		System.out.println("\n===== TEST 21: KEYSET AFTER REMOVAL =====");

		hm12.remove("Aa10");
		hm12.remove("Aa20");
		hm12.remove("Aa30");

		ArrayList<String> remaining = hm12.keySet();

		check("KeySet reflects removal", remaining.size() == 97);
		check("Removed key absent from KeySet",
		      !remaining.contains("Aa10"));
		check("Remaining key present in KeySet",
		      remaining.contains("Aa50"));


		// FINAL RESULT

		System.out.println("\n================================");
		System.out.println("       ALL TESTS COMPLETED      ");
		System.out.println("================================");

	}

}
