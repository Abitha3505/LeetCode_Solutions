class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String doubled = s + s;
        String inner = doubled.substring(1, doubled.length() - 1);
        return inner.contains(s);
    }
}