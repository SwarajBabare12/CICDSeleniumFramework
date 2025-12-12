package SeleniumProject.data;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class DataReader {
	
	  public List<HashMap<String, String>> getjsonContent() throws IOException {
		  
	String jsonContent =  FileUtils.readFileToString(new File(System.getProperty("user.dir")+"\\src\\test\\java\\SeleniumProject\\data\\PurchaseOrder.json"), StandardCharsets.UTF_8);
	     
		 ObjectMapper mapper = new ObjectMapper();
		 List<HashMap<String, String>>data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		 return data;
	  
	  }
	  
	 //++ java.lang.RuntimeException: com.fasterxml.jackson.core.JsonParseException: Unexpected character ('{' (code 123)): was expecting comma to separate Array entries


}
