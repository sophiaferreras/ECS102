// FileOperator
// ___________________________
//  - myFile : File 
//  - fileReader : Scanner
// _______________________________________
//  + getStringData(filename : String)  : ArrayList<String> 

import java.util.*;
import java.io.*;

public class FileOperator {
    private static File myFile;
    private static Scanner fileReader;

    public static ArrayList<String> getStringData(String filename){
        ArrayList<String> list = new ArrayList<>();

        try{
            myFile=new File(filename);
            fileReader=new Scanner(myFile);
            while(fileReader.hasNextLine()){
                list.add(fileReader.nextLine());
            }
        } catch(FileNotFoundException ex){
            System.out.println(ex.getMessage());
        }
        return list;
    }

    

}
