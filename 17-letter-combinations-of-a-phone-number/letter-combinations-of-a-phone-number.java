class Solution {
    public static String keys[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public void combination(String prefix,String digits,int offset,List<String> ans){
        if(offset>=digits.length()){
            ans.add(prefix);
            return;
        }
        String letters=keys[(digits.charAt(offset)-'0')];
        for(int i=0;i<letters.length();i++){
            combination(prefix+letters.charAt(i),digits,offset+1,ans);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits.length()==0 || digits==null) return ans;
        combination("",digits,0,ans);
        return ans;
    }
}