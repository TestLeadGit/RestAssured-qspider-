package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Get_Property 
{
	@Test
	public String get(String Key) throws IOException
	{
		FileInputStream fis=new FileInputStream("./properties/data.properties");
		Properties p=new Properties();
		p.load(fis);
		String val = p.getProperty(Key);
		return val;
	}

}
