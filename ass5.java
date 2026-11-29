import java.util.*;
import java.util.stream.*;
class ass5{
public static void main(String[]args){
	List<Integer> list=new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40, 10, 50, 30, 60));
	System.out.println(list);
	
	List<Integer> list2=list.stream().distinct().collect(Collectors.toList());
	System.out.println(list2);
}
} 