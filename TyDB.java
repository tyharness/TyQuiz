//package tyharness108;


import java.util.Scanner;  

public class TyDB {

private int k = 0;

private class  entry{
 String a;
 String b;
}

private entry[] entryList = new entry[5];



private int entryListLength(){
 return entryList.length;
}


private void resizeEntryList(int N){

 entry[] tempList = new entry[N];
 for (int i = 0; i< entryList.length; i++)
 {
   tempList[i] = entryList[i];
 }

entryList = tempList;

}


  
  public void addentry(String A, String B){
   
    if (k == entryList.length) {
       // System.out.println(entryList.length + " need to resize the array up");
        resizeEntryList(k+5);
       // System.out.println(entryList.length + " resized");
       }
    
    entry e = new entry();
    e.a = A;
    e.b = B;
    entryList[k] = e;
    k++;
    
  }


  public entry getEntry(int index){  
   entry e = new entry();
   e = entryList[index];
   return e;
  }

public void listEntries(){
 for(int i=0; i < k; i++){
   entry e = new entry();
   e = entryList[i];
   System.out.println(e.a + "  <----------->  " + e.b) ;
  }
}



public void quiz(String A, String B){
int p = 0;
int score = 0;
int Nquestions = 5;
entry[] incorrectEntry = new entry[5];

for (int m=0; m <Nquestions; m++){

System.out.print("\033[H\033[2J");
System.out.flush();




System.out.println(A + " to " + B + " quiz - choose an answer 1 to 3 ");

  //get 3  random numbers
  TyGetRandomNums grn = new TyGetRandomNums();  
  int rn[] =   grn.TyGetRandomNums(3,k);
  
/*
   //Debug
   for (int j=0; j < 3;j++){
          System.out.print(rn[j] + "\t");  
        }
      System.out.print("\n");  
*/
  
  //get 3 entries from the database
  entry[] e = new entry[3];
  
   for (int i=0; i<3;i++){   
      e[i] =  getEntry(rn[i]); 
    }


    //Choose a question
    int ansposition = (int)(Math.random()*2);   
    entry q = e[ansposition];
    

    System.out.println( "Q" + (m+1) + ")  " + q.a +    "\tCurrent Score = " + score +"\n---------------------------------");




 //shuffle all the entries
for(int s=0 ; s <10; s++){
int a =  (int)(Math.random()*2);
int b =  (int)(Math.random()*2);
entry tmp = e[a];
e[a] = e[b];
e[b] = tmp;
}



 for (int i=0; i<3;i++){
    System.out.println((i+1)+ ")" + e[i].b);
 }


int useranswer=0;

Scanner scanAnswer = new Scanner(System.in);  
useranswer = getAnswer(scanAnswer,"Choose answer 1 to 3",1,3);
  
 
if(e[useranswer-1].b == q.b){
  System.out.println("Correct........" + q.b + "==" + e[useranswer-1].b);
  score++;
  }else{
   System.out.println("Incorrect.......");
   incorrectEntry[p] = q;
   p++;
   }  


System.out.print("\033[H\033[2J");
System.out.flush();

System.out.println("Final score = " + score + " out of " + (m+1)  );
if(score==5){System.out.println("Well done.  You're on the way to becomming a Sanskrit genuis..");}
}


if(p>0){

 System.out.println("\nHere are the incorrect anwers for you to study:");

for ( int m=0; m <p; m++){
  System.out.println(incorrectEntry[m].a + "  " + incorrectEntry[m].b);
 }
 
 System.out.println("\n");
 
} 


System.out.println("Play Again? (Y/n)" );

Scanner scanYN = new Scanner(System.in);  // Create a Scanner object

boolean yes = getYesNo(scanYN,"Y/n");

if(yes==true){quiz(A,B);}

}

private int getAnswer(Scanner scanner, String prompt,int low, int high) {
    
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
    
    



private boolean getYesNo(Scanner scanner, String prompt) {
    
    String answer = scanner.next();
    
    while (!answer.equalsIgnoreCase("y") && !answer.equalsIgnoreCase("n")) {
        System.out.println(prompt);

        answer = scanner.next();
        if (!answer.equalsIgnoreCase("y") && !answer.equalsIgnoreCase("n")) {
            System.out.println("Please type 'y' or 'n'!\n");
        }
    }
    
    return answer.equalsIgnoreCase("y");
}


  public void main(){
    
   /* 
    System.out.println("TyDB ");
    System.out.println("EntryListLength "+ entryList.length + " " + entryListLength());
    addentry("ty","harness");
    addentry("bob","monkhouse");
    addentry("alice","house");
    addentry("jim","monk");
    addentry("ty","harness");
    addentry("bob","monkhouse");

    listEntries();
*/
  }

}
