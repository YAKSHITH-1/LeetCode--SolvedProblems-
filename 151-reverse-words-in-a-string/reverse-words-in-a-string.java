class Solution {
    public String reverseWords(String s) {
     String Trimmedstr=s.trim();

     String []strarr=Trimmedstr.split("\s+");

     List<String> Liststr = Arrays.asList(strarr);

     Collections.reverse(Liststr);

     return String.join(" ",Liststr);   
    }
}