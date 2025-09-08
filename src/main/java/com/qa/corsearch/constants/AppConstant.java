package com.qa.corsearch.constants;

import java.util.List;

public class AppConstant {
	
	public static final int DEFAULT_SHORT_TIME=5;
	public static final int DEFAULT_MEDIUM_TIME=10;
	public static final int DEFAULT_LONG_TIME=20;
	
	public static final String LOGIN_PAGE_TITLE="Home";
	public static final String LOGIN_PAGE_FRACTION_URL="portal.test.corsearch.com";
	
	public static List<String> expectedInboxPageTabsList=List.of("Saved Screenings",
			                                                      "POCA Online",
			                                                      "Stem Search",
			                                                      "Pharma-Check",
			                                                      "Search Reports",
			                                                      "Watched Marks",
			                                                      "Domain & Brand Reports",
			                                                      "All");

}
