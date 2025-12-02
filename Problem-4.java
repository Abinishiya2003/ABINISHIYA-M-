import java.util.*;
public class Main{
    
    public static void main (String [] args){

int[] arr = {1,2,8,9,12,46,76,82,15,20,30};
Map<Integer, Integer> result = new HashMap<>();

for (int key = 1; key <= 9; key++) {
    int count = 0;
    for (int n : arr) {
        if (n % key == 0) count++;
    }
    result.put(key, count);
}

System.out.println(result);
 }
}