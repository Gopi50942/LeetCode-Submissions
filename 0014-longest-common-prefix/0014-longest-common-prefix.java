class Solution {
    class Node {
        Node[] children = new Node[26];
        int count = 0;
    }
    Node root = new Node();
    public String longestCommonPrefix(String[] strs) {
        for (String word : strs) {
            Node curr = root;
            for (char ch : word.toCharArray()) {
                int index = ch - 'a';
                if (curr.children[index] == null) {
                    curr.children[index] = new Node();
                }
                curr = curr.children[index];
                curr.count++;
            }
        }
        StringBuilder ans = new StringBuilder();
        Node curr = root;
        for (int i = 0; i < strs[0].length(); i++) {
            int index = strs[0].charAt(i) - 'a';
            if (curr.children[index] == null ||
                curr.children[index].count != strs.length) {
                break;
            }
            ans.append(strs[0].charAt(i));
            curr = curr.children[index];
        }
        return ans.toString();
    }
}