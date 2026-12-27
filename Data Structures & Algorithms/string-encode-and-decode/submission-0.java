class Solution {
    public String encode(List<String> strs) {
        StringBuilder s = new StringBuilder();
        for (String a : strs) {
            s.append(a.length()).append('#').append(a);
        }
        return s.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int hashIdx = str.indexOf('#', i);
            int len = Integer.parseInt(str, i, hashIdx, 10); // Java 9+ zero-substring parse
            int start = hashIdx + 1;
            res.add(str.substring(start, start + len));
            i = start + len;
        }

        return res;
    }
}
