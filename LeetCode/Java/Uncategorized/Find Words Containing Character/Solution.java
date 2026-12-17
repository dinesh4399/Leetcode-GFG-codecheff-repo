
import java.util.*;

class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            
            char z[] = words[i].toCharArray();

            for (int j = 0; j < z.length; j++) {
                
                if (z[j] == x) {
                    result.add(i);
                    break;
                }
            }
        }

        return result;
    }
}
