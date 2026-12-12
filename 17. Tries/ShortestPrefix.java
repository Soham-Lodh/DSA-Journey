import java.util.*;
public class ShortestPrefix {
    static class Trie {
		class Node {
			Node[] child;
			boolean endOfWord;
            int freq;
			Node() {
				this.child = new Node[26];
				for (int i = 0; i < child.length; i++) {
					child[i] = null;
				}
				this.endOfWord = false;
                this.freq=0;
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
				temp.freq++;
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
        String[] ShortPrefix(String[] words){
            String[] result=new String[words.length];
            for(int i=0;i<words.length;i++){
                String word=words[i];
                Node temp=root;
                for(int j=0;j<word.length();j++){
                    temp=temp.child[word.charAt(j)-'a'];
                    if(temp.freq==1){
                        result[i]=word.substring(0,j+1);
                        break;
                    }
                }
            }
            return result;
        }
	}
    static Trie trie=new Trie();
    public static void main(String[] args) {
        String words[]={"zebra","dog","duck","dove"};
        for(int i=0; i<words.length; i++)trie.insert(words[i]);
        String result[]=trie.ShortPrefix(words);
        for(int i=0; i<result.length; i++)System.out.print(result[i]+" ");
    }
}
