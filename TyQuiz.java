/*
 * TyQuiz Version 1
 * 
 * I used to AI to generate the database files
 * 
 * 
To Compile:
javac TyQuiz.java TyDB.java TyGetRandomNums.java

To run:
java TyQuiz

------------------------------
To archive and create an entry point

Manifest.txt

Main-Class: TyQuiz
------------------------------

jar -cfm TySanskritQuiz.jar Manifest.txt *.class dataBase

to view the files in the jar
jar -tf TySanskritQuiz.jar

to extract all the files:
jar -xf TySanskritQuiz.jar

to run the application
java -jar TySanskritQuiz.jar
*/

//package tyharness108;


import java.util.Scanner;              
            
   
import java.io.File;                      
import java.io.BufferedReader;

import java.io.IOException;               

import java.io.InputStream;
import java.io.InputStreamReader;

import java.nio.charset.StandardCharsets;

import java.util.stream.Collectors;




public class TyQuiz{


public static String subs[] = new String[10];
//cant remember why I made this public

public static void main(String[] args) throws IOException{
   
System.out.print("\033[H\033[2J");
System.out.flush();

System.out.println("Sanskrit Quiz <by Ty Harness 2026>" );  
System.out.println("------------------------------------------------" ); 
System.out.println("Select your translation direction [1 to 5]" );
System.out.println("1) Sanskrit[transliteration] to Devanagari" );
System.out.println("2) Sanskrit[transliteration] to English" );
System.out.println("3) Sanskrit[Devanagari] to English" );
System.out.println("4) English to Sanskrit[Devanagari]" );
System.out.println("5) English to Sanskrit[transliteration]" );


//c1,c2 represents 2 cols in the csv db
//s1,s2 represent the name of those cols.
int c1 = 0; 
int c2 = 1;
String s1 = "";
String s2 = "";

Scanner scanchoice = new Scanner(System.in); 
int choice = getAnswer(scanchoice,"Choose 1 to 5",1,5);

if (choice==1){c1=0; s1 = "Sanskrit[transliteration]" ;   c2=1; s2 = "Sanskrit[Devanagari]";}
if (choice==2){c1=0; s1 = "Sanskrit[transliteration]" ;   c2=2; s2 = "English";}
if (choice==3){c1=1; s1 = "Sanskrit[transliteration]" ;   c2=2; s2 = "English";}
if (choice==4){c1=2; s1 = "English" ;                     c2=1; s2 = "Sanskrit[Devanagari]";}
if (choice==5){c1=2; s1 = "English" ;                     c2=0; s2 = "Sanskrit[transliteration]";}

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
System.out.println("2) Sanskrit Vowels/Consonants" );
System.out.println("3) Sanskrit Yoga Terminology" );
System.out.println("4) Sanskrit general dictionary" );


Scanner scanDBchoice = new Scanner(System.in);  // Create a Scanner object
int dbchoice = getAnswer(scanDBchoice,"Choose DB 1 to 4",1,4);


String filename = "";
if (dbchoice==1){filename  = "dataBase/SanskritNumbers.csv";}
if (dbchoice==2){filename  = "dataBase/SanskritLetters.csv";}
if (dbchoice==3){filename  = "dataBase/SanskritYogaTerms.csv";}
if (dbchoice==4){filename  = "dataBase/SanskritGeneralTerms.csv";}

String[] content = readTextFile(filename,true,c1,c2,s1,s2);
processDB(filename, content,true,c1,c2,s1,s2);

}


public static String[] readTextFile(String resourcePath, boolean commaseperated,int C1, int C2,String S1, String S2
) throws IOException {
        // Leading '/' resolves from the root of the JAR/classpath
        try (InputStream inputStream = TyQuiz.class.getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Resource not found: " + resourcePath);
            }
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                return reader.lines().collect(Collectors.joining("\n")).split("\n");
              
            }
        }
    }


 private static void processDB(String Filename, String[] lines, boolean commaseparated,int C1, int C2,String S1, String S2){

TyDB db = new TyDB();
 File myObj = new File(Filename);
 
  
     for(int k=0; k < lines.length; k++){
      //System.out.println(data[i]);
     
      String data = lines[k];


        if(commaseparated){
          data += ",";
          //work out how many data fields there per line
          //could use a header line!!!!
          
          //String subs[] = new String[10];  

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
          }//end for i

/*
for (int i=0; i<j; i++){
System.out.println(i + ")" + subs[i]);
}
*/
                   
          db.addentry(subs[C1],subs[C2]);  //add some data to the DB
        } //end of commasep
    } //end of for k


     db.quiz(S1,S2);//start the quiz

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



}
