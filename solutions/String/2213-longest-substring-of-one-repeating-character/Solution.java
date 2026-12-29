class Solution {

    class Node {
        int l, r;
        int len;
        int pre, suf, max;
        char leftChar, rightChar;
    }

    Node[] tree;
    char[] arr;

    public int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
        int n = s.length();
        arr = s.toCharArray();

        tree = new Node[4 * n];
        for (int i = 0; i < tree.length; i++)
            tree[i] = new Node();

        build(1, 0, n - 1);

        int m = queryIndices.length;
        int[] ans = new int[m];

        for (int i = 0; i < m; i++) {
            update(1, queryIndices[i], queryCharacters.charAt(i));
            ans[i] = tree[1].max;
        }

        return ans;
    }

    private void build(int idx, int l, int r) {
        Node node = tree[idx];
        node.l = l;
        node.r = r;
        node.len = r - l + 1;

        if (l == r) {
            node.pre = node.suf = node.max = 1;
            node.leftChar = node.rightChar = arr[l];
            return;
        }

        int mid = (l + r) / 2;
        build(idx * 2, l, mid);
        build(idx * 2 + 1, mid + 1, r);

        pull(idx);
    }

    private void update(int idx, int pos, char c) {
        Node node = tree[idx];

        if (node.l == node.r) {
            arr[pos] = c;
            node.leftChar = node.rightChar = c;
            node.pre = node.suf = node.max = 1;
            return;
        }

        int mid = (node.l + node.r) / 2;

        if (pos <= mid)
            update(idx * 2, pos, c);
        else
            update(idx * 2 + 1, pos, c);

        pull(idx);
    }

    private void pull(int idx) {
        Node node = tree[idx];
        Node left = tree[idx * 2];
        Node right = tree[idx * 2 + 1];

        node.len = left.len + right.len;
        node.leftChar = left.leftChar;
        node.rightChar = right.rightChar;

        node.pre = left.pre;
        if (left.pre == left.len && left.rightChar == right.leftChar) {
            node.pre = left.len + right.pre;
        }

        node.suf = right.suf;
        if (right.suf == right.len && left.rightChar == right.leftChar) {
            node.suf = right.len + left.suf;
        }

        node.max = Math.max(left.max, right.max);

        if (left.rightChar == right.leftChar) {
            node.max = Math.max(node.max, left.suf + right.pre);
        }
    }
}