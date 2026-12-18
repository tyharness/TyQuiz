/*

jar -tf TyQuiz.jar   look at the contents
jar -xf TyQuiz.jar   xtract the files

jar -cfm TyQuiz.jar Manifest.txt *.class 'TyDB$entry.class' *.csv *.java

cant figure the internal loader class yet???? Needs to be there but only
seems to worker after javac


------------------------------
Manifest.txt

Main-Class: TyQuiz
------------------------------

jar -cfm TyQuiz.jar Manifest.txt dataBase



*/

//package tyharness108;

import java.util.*;
import java.io.FileWriter;                // Import the FileWriter class
import java.io.IOException;               // Import the IOException class
import java.io.FileNotFoundException;     // Import this class to handle errors
import java.util.Scanner;                 // Import the Scanner class to read text files
import java.io.File;                      // Import the File class

import java.io.BufferedReader;
import java.io.FileReader;


public class TyQuiz{


public static String subs[] = new String[10];


public static void main(String[] args){
   
System.out.print("\033[H\033[2J");
System.out.flush();

System.out.println("Sanskrit Quiz - by Ty Harness" );  
System.out.println("------------------------------------------------" ); 
System.out.println("Select your translation direction [1 to 5]" );
System.out.println("1) Sanskirt Transliteration to Devangari" );
System.out.println("2) Sanskrit Transliteration to English" );
System.out.println("3) Sanskrit Devangari to English" );
System.out.println("4) English to Sanskrit Devangari" );
System.out.println("5) English to Sanskrit Transliteration" );


//c1,c2 represents 2 cols in the csv db
//s1,s2 represent the name of those cols.
int c1 = 0; 
int c2 = 1;
String s1 = "";
String s2 = "";

Scanner scanchoice = new Scanner(System.in); 
int choice = getAnswer(scanchoice,"Choose 1 to 5",1,5);

if (choice==1){c1=0; s1 = "Sanskirt Transliteration" ;  c2=1; s2 = "Sanskrit Devangari";}
if (choice==2){c1=0; s1 = "Sanskirt Transliteration" ;  c2=2; s2 = "English";}
if (choice==3){c1=1; s1 = "Sanskrit Devangari" ;        c2=2; s2 = "English";}
if (choice==4){c1=2; s1 = "English" ;                   c2=1; s2 = "Sanskrit Devangari";}
if (choice==5){c1=2; s1 = "English" ;                   c2=0; s2 = "Sanskirt Transliteration";}

/*
0,1 Sanskirt Transliteration to Devangari
0,2 Sanskrit Transliteration to English
1,2 Sanskrit Devangari to English
2,1 English to Sanskrit Devangari
2,0 English to Sanskrit Transliteration   
*/   
   
System.out.print("\033[H\033[2J");
System.out.flush();
  
System.out.println("Select your quiz DataBase [ 1 to 4 ]:" );
System.out.println("------------------------------------------------" ); 
System.out.println("1) Sanskrit Numbers" );
System.out.println("2) Sanskrit Vowels/Consanants" );
System.out.println("3) Sanskrit Yoga Termiology" );
System.out.println("4) Sanskirt general dictionary" );


Scanner scanDBchoice = new Scanner(System.in);  // Create a Scanner object
int dbchoice = getAnswer(scanDBchoice,"Choose DB 1 to 4",1,4);

if (dbchoice==1){ReadFromFile("dataBase/SanskritNumbers.csv",true,c1,c2,s1,s2);}
if (dbchoice==2){ReadFromFile("dataBase/SanskritLetters.csv",true,c1,c2,s1,s2);}
if (dbchoice==3){ReadFromFile("dataBase/SanskritYogaTerms.csv",true,c1,c2,s1,s2);}
if (dbchoice==4){ReadFromFile("dataBase/SanskritGeneralTerms.csv",true,c1,c2,s1,s2);}


/*
if (dbchoice==1){ReadFile("dataBase/SanskritNumbers.csv",true,c1,c2,s1,s2);}
if (dbchoice==2){ReadFile("dataBase/SanskritLetters.csv",true,c1,c2,s1,s2);}
if (dbchoice==3){ReadFile("dataBase/SanskritYogaTerms.csv",true,c1,c2,s1,s2);}
if (dbchoice==4){ReadFile("dataBase/SanskritGeneralTerms.csv",true,c1,c2,s1,s2);}

//ReadFile("dataBase/SanskritYogaTerms.csv",true,c1,c2,s1,s2);
*/
    

  }

private static int getAnswer(Scanner scanner, String prompt,int low, int high) {
    
    int value = 0;
    while (value < low || value > high) {
        System.out.println(prompt);

        while (!scanner.hasNextInt()) {
            System.out.println("That's not a number! Try again:");
            scanner.next();
            //System.out.println(prompt);
        }

        value = scanner.nextInt();
        if (value < low || value > high) {
           System.out.println("Valid answers are " + low + " to " + high + " only");
        }
    }
    return value;
}

/*
private static String readFileFromResource(String filePath) {
    try (InputStream inputStream = FileIOUtil.class.getResourceAsStream(filePath)) {
        String result = null;
        if (inputStream != null) {
            result = new BufferedReader(new InputStreamReader(inputStream))
              .lines()
              .collect(Collectors.joining("\n"));
        }
        return result;
    } catch (IOException e) {
        LOG.error("Error reading file:", e);
        return null;
    }
}
*/

private static void  ReadFile(String Filename,boolean commaseperated,int C1, int C2,String S1, String S2){

TyDB db = new TyDB();


try (BufferedReader br = new BufferedReader(new FileReader(Filename))) {
      String data;
      while ((data = br.readLine()) != null) {
       // System.out.println(line);

if(commaseperated){

          data += ",";
          


          String temp = new String();
          int j = 0;
          
           for (int i=0; i< data.length(); i++){
            
             if (data.charAt(i) == ','  ) {
            
              //System.out.println(i);
              subs[j] = temp;
              //System.out.println(j + ")" + subs[j]);
              j++;
              temp = "";
             }else {temp+= data.charAt(i);
             }

           }



          db.addentry(subs[C1],subs[C2]);  //add some data to the DB


        }else{
       // System.out.println(data);
        }
        
  





      }
    } catch (IOException e) {
      System.out.println("Error reading file.");
    }
    
   //db.listEntries();
   db.quiz(S1,S2);  
    
    
  }




private static void  ReadFromFile(String Filename,boolean commaseperated,int C1, int C2,String S1, String S2) {

TyDB db = new TyDB();

 File myObj = new File(Filename);

    // try-with-resources: Scanner will be closed automatically
    try (Scanner myReader = new Scanner(myObj)) {
      while (myReader.hasNextLine()) {
        String data = myReader.nextLine();
        
        
        if(commaseperated){

          data += ",";
          


          String temp = new String();
          int j = 0;
          
           for (int i=0; i< data.length(); i++){
            
             if (data.charAt(i) == ','  ) {
            
              //System.out.println(i);
              subs[j] = temp;
              //System.out.println(j + ")" + subs[j]);
              j++;
              temp = "";
             }else {temp+= data.charAt(i);
             }

           }



          db.addentry(subs[C1],subs[C2]);  //add some data to the DB


        }else{
       // System.out.println(data);
        }
        
     


      }
    } catch (FileNotFoundException e) {
      System.out.println("DB file missing or corrupted");
      //e.printStackTrace();
    }



 //db.listEntries();
   db.quiz(S1,S2);
}


private static void  WriteToFile(String Filename, String[] items) {

    try {
       
      FileWriter myWriter = new FileWriter(Filename,false);
      //fout = new FileWriter("filename.txt", true);

      for (int j=0;  j< items.length;j++){
      myWriter.write(items[j]);
      }

      myWriter.close();  // must close manually
      System.out.println("Successfully wrote to the file. Now Read back\n\n");

    } catch (IOException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
  
}






public static void writeoutsamplefile(){

 String[] items = new String[11];

items[0]  = "Tadasana,ताडासन,Mountain Pose,Mountain\n";
items[1]  = "Vrksasana,वृक्षासन,Tree Pose,Tree\n";
items[2]  = "Utthita Trikonasana,उत्थित त्रिकोणासन,Extended Triangle Pose,Triangle\n";
items[3]  = "Parivrtta Trikonasana,परिवृत्त त्रिकोणासन,Revolved Triangle Pose,RevTriangle\n";
items[4]  = "Utthita Parsvakonasana,उत्थित पार्श्वकोणासन,Extended Side Angle Pose,ExSideAngle\n";
items[5]  = "Parivrtta Parsvakonasana,परिवृत्त पार्श्वकोणासन,Revolved Side Angle Pose,RevSideAngle\n";
items[6]  = "Virabhadrasana I,वीरभद्रासन १,Warrior I Pose,War1\n";
items[7]  = "Virabhadrasana II,वीरभद्रासन २,Warrior II Pose,War2\n";
items[8]  = "Virabhadrasana III,वीरभद्रासन ३,Warrior III Pose,War3\n";
items[9]  = "Ardha Chandrasana,अर्धचन्द्रासन,Half Moon Pose,War4\n";
items[10] = "Utthita Hasta Padangusthasana,उत्थित हस्त पादाङ्गुष्ठासन,Extended Hand-to-Big-Toe Pose,HandBigToe\n";

WriteToFile("san.csv",items);


 }

}
