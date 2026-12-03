class Solution {
    public boolean isNumber(String s) {
        boolean digit = false;
        boolean dot = false;
        boolean exp = false;
        boolean digitAfterExp = true;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                digit = true;
                digitAfterExp = true;
            }
            else if (ch == '+' || ch == '-') {
                // Sign is allowed only at the beginning
                // or immediately after e/E
                if (i > 0 && s.charAt(i - 1) != 'e'
                          && s.charAt(i - 1) != 'E') {
                    return false;
                }
            }
            else if (ch == '.') {
                // Dot is not allowed after exponent
                // or if another dot already exists
                if (dot || exp) {
                    return false;
                }
                dot = true;
            }
            else if (ch == 'e' || ch == 'E') {
                // Exponent requires a digit before it
                // and can appear only once
                if (exp || !digit) {
                    return false;
                }
                exp = true;
                digitAfterExp = false;
            }
            else {
                return false;
            }
        }

        return digit && digitAfterExp;
    }
}