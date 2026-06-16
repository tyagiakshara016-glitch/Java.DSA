import java.util.*;

public class Hafreq {
    public static void main(String[] args) {
        int arr[] = {2, 1, 2, 3, 1, 4, 2};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        System.out.println(map);
    }
}