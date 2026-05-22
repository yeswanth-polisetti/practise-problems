package psudo.com;
import java.util.*;
import java.util.Map.Entry;

public class PracticeMap {

	public static void main(String[] args) {
		Map<Integer, String> m = new HashMap<>();
		m.put(506550, "Hydrabad");
		m.put(607600, "Banglore");
		m.put(701760,"Chennai");
		
		Set<Entry<Integer,String>> entries =  m.entrySet();
		
		for(Entry<Integer,String> entry : entries) {
			Integer key = entry.getKey();
			String value = entry.getValue();
			System.out.println(key+ " >>>>>> "+ value);
		}
		
	}

}
