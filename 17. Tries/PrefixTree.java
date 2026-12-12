import java.util.*;
class PrefixTree {

	static class Trie {

		class Node {

			Node[] child;
			boolean endOfWord;

			Node() {
				this.child = new Node[26];
				for (int i = 0; i < child.length; i++) {
					child[i] = null;
				}
				this.endOfWord = false;
			}
		}
		Node root;

		Trie() {
			root = new Node();
		}

		void insert(String word) {
			Node temp = root;
			for (int i = 0; i < word.length(); i++) {
				int k = (int)(word.charAt(i) - 'a');
				if (temp.child[k] == null) {
					temp.child[k] = new Node();
					temp = temp.child[k];
				} else {
					temp = temp.child[k];
				}
			}
			temp.endOfWord = true;
		}

		boolean WordSearch(String word) {
			Node temp = root;
			for (int i = 0; i < word.length(); i++) {
				if (temp.child[word.charAt(i) - 'a'] == null) {
					return false;
				} else {
					temp = temp.child[word.charAt(i) - 'a'];
				}
			}
			return temp.endOfWord == true;
		}

		boolean search(String word) {
			Node temp = root;
			for (int i = 0; i < word.length(); i++) {
				if (temp.child[word.charAt(i) - 'a'] == null) {
					return false;
				} else {
					temp = temp.child[word.charAt(i) - 'a'];
				}
			}
			return true;
		}

		void allWords(StringBuffer word, List<String> list, Node temp) {
			if (temp == null) {
				return;
			}
			if (temp.endOfWord == true) {
				list.add(word.toString());
			}
			for (int i = 0; i < 26; i++) {
				if (temp.child[i] != null) {
					char ch = (char) ('a' + i);
					word.append(ch);
					allWords(word, list, temp.child[i]);
					word.deleteCharAt(word.length() - 1);
				}
			}

		}
        void delete(){
            for(int i=0;i<26;i++){
                root.child[i]=null;
            }
        }
	}
    static Trie trie=new Trie();
	public static void main(String[] args) {

		trie.insert("apple");
		trie.insert("app");
		trie.insert("banana");
		trie.insert("bat");
		trie.insert("ball");

		System.out.println(trie.WordSearch("apple"));
		System.out.println(trie.WordSearch("app"));
		System.out.println(trie.WordSearch("ban"));
		System.out.println(trie.WordSearch("cat"));

		System.out.println(trie.search("app"));
		System.out.println(trie.search("ba"));
		System.out.println(trie.search("xyz"));

		trie.insert("apple");

		List<String> list = new ArrayList<>();
		trie.allWords(new StringBuffer(), list, trie.root);

		System.out.println(list);
		trie.delete();
		System.out.println("########################################################");
		String words1[]={"i","like","sam","samsung","jose","yooo"};
		for (String word : words1) {
			trie.insert(word);
		}
		System.out.println(wordbreak("ilikesamsung"));
		trie.delete();
	}
	static boolean wordbreak(String key) {
	    if(key.length()==0)return true;
		int n=key.length();
		for(int i=1; i<=n; i++) {
			boolean a=trie.search(key.substring(0,i));
			boolean b=wordbreak(key.substring(i));
			if(a && b)return true;
		}
		return false;
	}
}
