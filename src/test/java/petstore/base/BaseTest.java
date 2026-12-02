package petstore.base;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

public class BaseTest {

    /*
     Reads one array from a data json file and returns each row as "field1,field2,field3"
     (the same format every test splits with data.split(","))
    */
    protected String[] readData(String FilePath, String Key, String... Fields) throws Exception
    {
        //parsing the file
        JSONParser jsonParser= new JSONParser();
        //FilePath is relative to the classpath (src/test/resources), e.g. "testdata/pet-test-data.json"
        InputStream stream = BaseTest.class.getClassLoader().getResourceAsStream(FilePath);
        if (stream == null) {
            throw new IllegalArgumentException("Test data file not found on classpath: " + FilePath);
        }
        try (Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8))
        {
            JSONObject jsonObject= (JSONObject) jsonParser.parse(reader);//will hold all data readed

            JSONArray array=(JSONArray) jsonObject.get(Key);
            String arr[]=new String[array.size()];
            for(int i=0;i<array.size();i++)
            {
                JSONObject row=(JSONObject) array.get(i);
                StringBuilder line=new StringBuilder();
                for(int j=0;j<Fields.length;j++)
                {
                    if(j>0) line.append(",");
                    line.append((String) row.get(Fields[j]));
                }
                arr[i]=line.toString();
            }
            return arr;
        }
    }
}
