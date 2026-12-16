package Config;

import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {

	public static Properties loadPropertyFile(String fileName) {

	    Properties props = new Properties();

	    try {
	        InputStream inStream =
	            PropertyReader.class.getClassLoader()
	                .getResourceAsStream(fileName);

	        props.load(inStream);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return props;
	}

	
}