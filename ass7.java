import java.util.*;
import java.util.stream.*;
class ass7{
	
public static void main(String[]args){
	List<Integer> list=new ArrayList<>(Arrays.asList(15, 45, 10, 60, 30, 20));
	List<Integer> list2=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
	System.out.println(list2);
	
}
}