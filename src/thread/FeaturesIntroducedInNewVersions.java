package thread;

public class FeaturesIntroducedInNewVersions {

	public static void main(String[] args) {

		String json = "{\r\n" + "    \"type\":\"delete\",\r\n" + "    \"value\":\"ff\"\r\n" + "}";

		System.out.println(json);

		// new way
		String s2 = """
				{
				    "type": "delete",
				    "value": "ff"
				}
					""";
		System.out.println(s2);
		
		int result;

		String day = "TUE";
		switch (day) {
		    case "MON":
		        result = 1;
		        break;
		    default:
		        result = 0;
		}
		
		System.out.println("result is "+result);
		
		
		int result2 = switch(day) {
	    case "MON" -> 1;
	    case "TUE" -> 2;
	    default -> 0;
		};
	    System.out.println("reust2 is "+result2);
	
	}
}

//
//{
//    "type":"delete",
//    "value":"ff"
//}