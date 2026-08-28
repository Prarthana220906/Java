import java.io.BufferReader;
import java.util.*;
import java.io.*;

public class exception {
    private static BufferedReader reader;

    public static void main(String[]args){
        String configFile = "configFile";
        BufferReader br = null; 
        try{
            reader = new BufferedReader(new FileReader(configFile));
            String classname = reader.readLine();
            if(classname==null || classname.equals("")){
                System.out.println(configFile + " is empty");
                return;
            }
            classname=classname.substring(classname.lastIndexOf(".")+1);
            System.out.println("Class name: "+ classname);
            class <?> reportClass = null;
            try{
                reportClass = Class.forName(classname);
            } catch (ClassNotFoundException e) {
                System.out.println(configFile + " not found");
                e.printStackTrace();
            } catch(Exception e){
                throw new RuntimeException (e);
                System.out.println("IOException");
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
