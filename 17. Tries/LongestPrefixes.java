
import java.util.*;

public class LongestPrefixes {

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
                int k = (int) (word.charAt(i) - 'a');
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

        void delete() {
            for (int i = 0; i < 26; i++) {
                root.child[i] = null;
            }
        }

        String longest(String[] words) {
            for (String word : words) {
                trie.insert(word);
            }
            String ans = "";
            for (String word : words) {
                Node temp = trie.root;
                boolean flag = true;
                for (int i = 0; i < word.length() && flag; i++) {
                    if (temp.child[word.charAt(i) - 'a'] != null && temp.child[word.charAt(i) - 'a'].endOfWord == true) {
                        temp = temp.child[word.charAt(i) - 'a'];
                    } else {
                        flag = false;
                    }
                }
                if (flag) {
                    if (word.length() > ans.length()
                            || (word.length() == ans.length() && word.compareTo(ans) < 0)) {
                        ans = word;
                    }
                }

            }
            return ans;
        }
    }
    static Trie trie = new Trie();

    public static void main(String[] args) {
        String[] words = {"apple", "app", "apricot", "banana", "bat", "ball", "a", "ap", "appl", "apply"};
        String longestPrefix = trie.longest(words);
        System.out.println("The longest word with all prefixes present is: " + longestPrefix);
    }
}
