import java.util.ArrayList;
import java.util.List;

public class FindOutlier {

    public static void main(String[] args) {
        System.out.println(find(new int[]{8, 11, 3, 7, 17}));
    }

    static int find(int[] integers) {
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();
        int increment = 0;
        for (int i : integers){
            if (i % 2 == 0) {
                even.add(i);
            } else {
                odd.add(i);
            }
            if (even.size() >= 2 && odd.size() == 1) {
                return odd.getFirst();
            }
            if (odd.size() >= 2 && even.size() == 1) {
                return even.getFirst();
            }
            increment++;
            System.out.println(increment);
        }
        return odd.size() == 1 ? odd.getFirst() : even.getFirst();
    }
}
