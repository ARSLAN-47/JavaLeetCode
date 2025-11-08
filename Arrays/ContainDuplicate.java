import javax.swing.table.TableRowSorter;
import java.util.HashSet;


public class ContainDuplicate {


    public boolean duplicate(int[] nums) {
        HashSet<Integer> set= new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return true;
            }
            set.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,7};
        ContainDuplicate containDuplicate = new ContainDuplicate();
        System.out.println("contain duplicate : "+containDuplicate.duplicate(arr));
    }

}
