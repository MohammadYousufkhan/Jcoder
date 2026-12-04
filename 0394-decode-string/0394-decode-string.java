class Solution {
    public String decodeString(String s) {
    Deque<Integer> counts = new ArrayDeque<>();
    Deque<StringBuilder> strs = new ArrayDeque<>();
    StringBuilder cur = new StringBuilder();
    int num = 0;
    for (char c : s.toCharArray()) {
        if (Character.isDigit(c)) num = num * 10 + (c - '0');
        else if (c == '[') {
            counts.push(num); strs.push(cur);
            num = 0; cur = new StringBuilder();
        } else if (c == ']') {
            StringBuilder prev = strs.pop();
            prev.append(cur.toString().repeat(counts.pop()));
            cur = prev;
        } else cur.append(c);
    }
    return cur.toString();
}
}