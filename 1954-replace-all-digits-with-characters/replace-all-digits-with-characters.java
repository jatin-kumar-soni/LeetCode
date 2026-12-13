class Solution {
    public String replaceDigits(String s) {
        char[] ch=s.toCharArray();
        for(int i=0;i<ch.length;i++)
        {
            if(Character.isDigit(ch[i]))
            {

                ch[i]=(char)(ch[i-1]+(ch[i]-'0'));
            }
        }
       StringBuilder str= new StringBuilder("");
       for(int i=0;i<ch.length;i++)
       {
            str.append(ch[i]);
       }
       return str.toString();

        
    }
}