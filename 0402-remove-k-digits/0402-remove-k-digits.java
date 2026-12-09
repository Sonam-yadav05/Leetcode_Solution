class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> dq = new ArrayDeque<>();

        for (int i = 0; i < num.length(); i++) {
            char ch = num.charAt(i);

            while (k > 0 && !dq.isEmpty() && dq.peekLast() > ch) {
                dq.pollLast();
                k--;
            }

            dq.addLast(ch);
        }

        while (k > 0) {
            dq.pollLast();
            k--;
        }

        while (!dq.isEmpty() && dq.peekFirst() == '0') {
            dq.pollFirst();
        }

        if (dq.isEmpty()) return "0";

        StringBuilder sb = new StringBuilder();

        while (!dq.isEmpty()) {
            sb.append(dq.pollFirst());
        }

        return sb.toString();
    }
}