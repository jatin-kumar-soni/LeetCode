class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sg= new StringBuilder();
        for(int i=0;i<words.length;i++)
        {
            sg.append(words[i]);
            if(sg.toString().equals(s))
            {
                return true;
            }
            if(sg.length() > s.length())
            {
                return false;
            }
        }
        return false;
    }
}