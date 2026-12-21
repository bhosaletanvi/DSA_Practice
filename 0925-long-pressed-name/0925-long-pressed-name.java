// class Solution {
//     public boolean isLongPressedName(String name, String typed) {
//         int j=0;
//         for(int i=0;i<name.length();i++){
//             if(j==typed.length()){
//                     return false;
//                 }
//             while(name.charAt(i)!=typed.charAt(j)){
//                 j++;
//                 if(j==typed.length()){
//                     return false;
//                 }
//             }
//             j++;
//         }
//         if(j!=typed.length()){
//             while(j!=typed.length()){
//                 if(name.charAt(name.length()-1)!=typed.charAt(j)){
//                     return false;
//                 }
//                 j++;
//             }
//         }
//         return true;
//     }
// }
class Solution {
    public boolean isLongPressedName(String name, String typed) {
        int i = 0, j = 0;

        while (j < typed.length()) {

            if (i < name.length() && name.charAt(i) == typed.charAt(j)) {
                i++;
                j++;
            }
            else if (j > 0 && typed.charAt(j) == typed.charAt(j - 1)) {
                j++;
            }
            else {
                return false;
            }
        }

        return i == name.length();
    }
}