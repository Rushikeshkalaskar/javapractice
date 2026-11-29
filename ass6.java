import java.util.*;
import java.util.stream.*;
class ass6{
	public static void main(String[]args){
		List<Integer> list=new ArrayList<>(Arrays.asList(50, 10, 40, 20, 30));
		List<Integer> list2=list.stream().sorted().collect(Collectors.toList());
		System.out.println("sorted list : " +list2 );
	}
}