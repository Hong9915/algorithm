/*
HashSet으로 바꾼다음에 번호 처음부터 크기벼로 정렬? 
*/
import java.util.*;

class Solution {
    public boolean solution(String[] phone_book) {
        Set<String> set = new HashSet<>();
        
        for (String phone : phone_book){
            set.add(phone);
        }
        
        for (String phone : phone_book){
            for (int i = 1 ; i < phone.length(); i++ ){
                if (set.contains(phone.substring(0,i))){
                    return false;
                }
            }
        }
        
        
        return true;
    }
}