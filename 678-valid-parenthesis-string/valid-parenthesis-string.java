class Solution {
    public boolean checkValidString(String s) {
        int minOpen = 0;
        int maxOpen = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                minOpen++;
                maxOpen++;
            }
            else if (ch == ')') {
                minOpen--;
                maxOpen--;
            }
            else { // '*'
                minOpen--;
                maxOpen++;
            }

            if (maxOpen < 0) {
                return false;
            }

            if (minOpen < 0) {
                minOpen = 0;
            }
        }
        return minOpen == 0;
    }
}


// Basic Recursion - By trying out all possible combinations (Brute Force)
//we can also apply dp after writing recursion (Better Solution)

// class Solution {
//     public boolean checkValidString(String s) {
//         return f(s , 0 , 0);
//     }
//     boolean f(String s , int cnt , int idx){
//         if(cnt < 0) return false;
//         if(idx == s.length()) return cnt == 0;
//         if(s.charAt(idx) == '(') return f(s , cnt+1 , idx+1);
//         else if(s.charAt(idx) == ')') return f(s , cnt-1 , idx+1);
//         else return f(s , cnt , idx+1) || f(s , cnt+1 , idx+1) || f(s , cnt-1 , idx+1);    
//     }
// }