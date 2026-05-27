import java.util.LinkedList;
public class Min_MaxLL {

    public static void main(String args[]){
        LinkedList<Integer> list=new LinkedList<>();
        list.add(10);
        list.add(20);   
        list.add(5);
        list.add(15);
        System.out.println("the list is: "+list);
        int min=min(list);
        int max=max(list);
        System.out.println("the minimum element is: "+min);
        System.out.println("the maximum element is: "+max);


    }
    public static int max(LinkedList <Integer> list){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++){
            if(list.get(i)>max){
                max=list.get(i);
            }
        }
        return max;
    }
    public static int min(LinkedList <Integer> list){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<list.size();i++){
            if(list.get(i)<min){
                min=list.get(i);
            }
        }
        return min;
    }
    
    
    
}
