// Last updated: 12/8/2026, 11:22:21 AM
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character>stack=new Stack<>();
4        for(int i=0;i<s.length();i++){
5            char ch=s.charAt(i);
6            if(ch=='('||ch=='{'||ch=='['){
7                stack.push(ch);
8            }
9            else{
10                if(stack.isEmpty()){
11                    return false;
12                    }
13                    char top=stack.pop();
14                    if((ch==')'&&top!='(')||(ch==']'&&top!='[')||(ch=='}'&&top!='{')){
15                        return false;
16                    }
17            }
18        }
19        return stack.isEmpty();
20        
21        
22    }
23}