package com.DemoWebShop_GenericUtility;

import java.time.LocalDateTime;

public class javaUtiltiy {
	
	public String dataAndTime()
	{
		String value = LocalDateTime.now().toString().replace(":", "").replace("-", "").replace(".", "");
		return value;
	}

}
