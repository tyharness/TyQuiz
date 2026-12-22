/*
 * For instructions see TyQuiz.java
 */
 
//package tyharness108;

public class TyGetRandomNums{
	
	private int N;
	private int K;
	
	public int[] TyGetRandomNums(int n, int k){		
		N=n;
		K=k;
		
		int rn[] = new int[N];
		
	   for (int i=0;i<N;i++){
         rn[i] = (int)(Math.random()*K);
        }
	
	//sort the numbers in order
boolean swap = true;

int j=0;

//sort numbers ascending
while(swap==true){    
    while(j<N-1){
     swap = false;

     if (rn[j] > rn[j+1]){
       int tmp = rn[j];
       rn[j] = rn[j+1];
       rn[j+1] = tmp;
       swap = true;
       j = 0;
       }else{
       j++;
       }
    }
}
//remove duplicates
swap = true;
j = 0;
while(swap==true){    
    while(j<N-1){
     swap = false;
     if (rn[j]==rn[j+1]){
     // System.out.println("found same " + rn[j]);
       if (rn[j+1] >= k-1){ rn[j+1] = rn[j]-1; }else{rn[j+1] =  rn[j]+1;}
       swap = true;
       j = 0;
       }else{
       j++;
       }
    }
}
	
	
	 return rn;
	
	}
	
	public static void main (String[] args) {
		
	}
}

