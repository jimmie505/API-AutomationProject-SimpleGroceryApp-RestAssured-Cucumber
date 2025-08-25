package resources;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class Utils {
    private static RequestSpecification req;

    //TODO :
    public static RequestSpecification requestSpecs () throws IOException {
        if (req==null) {
            PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));
            req = new RequestSpecBuilder()
                    .addFilter(RequestLoggingFilter.logRequestTo(log))
                    .addFilter(ResponseLoggingFilter.logResponseTo(log))
                    .addHeader("Content-Type", "application/json")
                    .setBaseUri(getPropertiesData("baseUrl"))
                    .build();
            return req;
        }
        return req;
    }


    //TODO :
    public static String getPropertiesData(String key) throws IOException {
      Properties properties = new Properties();
      FileInputStream fis = new FileInputStream("D:\\Automation_Projects\\01-RestAssured\\SimpleGroceryApp\\src\\test\\java\\resources\\environment.properties");
      properties.load(fis);
      return properties.getProperty(key);
     }

     //TODO : Function to get jsonData
    public String getJsonData(String key){
        try {
            FileReader fileReader = new FileReader("D:\\Automation_Projects\\01-RestAssured\\SimpleGroceryApp\\src\\test\\java\\resources\\jsonData.json");
            JsonElement jsonElement = JsonParser.parseReader(fileReader);
            return jsonElement.getAsJsonObject().get(key).getAsString();
        }catch (Exception e){
            e.printStackTrace();
        }
       return "";
    }

    //TODO :
    public static String getJsonPath(Response response, String key){
      JsonPath js = new JsonPath(response.asString());
    return js.getString(key);
     }


    //TODO :
     public static String generateNewMail(){
     String time = new SimpleDateFormat("HHmmssSSS").format(new Date());
      return  "testUser"+time+"@example.com";
        }

}
