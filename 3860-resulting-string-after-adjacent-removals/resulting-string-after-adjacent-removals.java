class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            int len = st.length();
            if (len > 0) {
                char top=st.charAt(len-1);
                if(adj(c,top)){
                    st.deleteCharAt(len-1);
                    continue;
                }
            }
            st.append(c);
        }
      return st.toString();
    }

    private boolean adj(char a, char b) {
        int dif = Math.abs(a - b);
        return dif == 1 || dif == 25;
    }
}