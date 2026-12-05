
class Solution {
    public String resultingString(String s) {

        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (st.length() > 0) {

                char top = st.charAt(st.length() - 1);

                int diff = Math.abs(ch - top);

                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(ch);
        }

        return st.toString();
    }
}
