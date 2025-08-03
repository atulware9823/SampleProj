import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class SortArraList {

	public static void main(String[] args) {
		List<String> sList = new ArrayList<String>();
		sList.add("Atul");
		sList.add("Shital");
		sList.add("Prathmesh");
		sList.add("Vinay");
		System.out.println(sList);
		/*
		 * for (String string : sList) { System.out.println(string); }
		 */
		
		System.out.println("Sorted ArrayList:");
		Collections.sort(sList);
		System.out.println(sList);
	}

}
