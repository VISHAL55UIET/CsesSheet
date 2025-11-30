
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class mergeThreeSortedArray {
    public static List<Integer> merge(List<Integer>list1,List<Integer>list2,List<Integer>list3){
        ArrayList<Integer>list =  new ArrayList<>();
        list.addAll(list1);
        list.addAll(list2);
        list.addAll(list3);
        Collections.sort(list);
        return list;
    }
     public static void main(String[] args) {
        List<Integer> list1= Arrays.asList(1, 2, 3, 4,5);
        List<Integer> list2 = Arrays.asList(2,3,4);
        List<Integer> list3= Arrays.asList(4,5,6,7);
        List<Integer> list = merge(list1, list2, list3);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
     }
}
