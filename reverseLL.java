import java.util.LinkedList;

public class reverseLL {

    public static void reverse(LinkedList<Integer> list){

        int left = 0;
        int right = list.size()-1;

        while(left < right){

            int temp = list.get(left);

            list.set(left, list.get(right));

            list.set(right,temp);

            left++;
            right--;
        }
    }

    public static void main(String args[]){

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Original: " + list);

        reverse(list);

        System.out.println("Reversed: " + list);
    }
}