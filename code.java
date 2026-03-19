 //***************** PSEUDOCODE *********************
 // ====================== Start ARRAY  =======================
//Declaration of 1D Array
/*----------Example 1 :- Print Array--------------
 Declare arr : Array [0:4] of Integer
 FOR i := 0 TO 4 
    Read arr[i]
 END FOR
  FOR i := 0 TO 4 
    Print arr[i]
  END FOR
 */
// Java Program Start
/*import java.util.*;
class  code{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        for( int i=0; i<4;i++){
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < 4; i++) {
         System.out.println(arr[i]);   
        } 

    }
}
/*------------------Example :- Sum all elements in the Array-------------------
Declare arr : Array[4] of Integer
Declare sum : Integer
set sum = 0 
for i = 0 to 4
    read arr[i]
end for
for i = 0 to 4:
    sum = sum+arr[i]
end for 
Print sum
 */
/* 
import  java.util.*;
class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        int sum=0;
        for(int i =0 ; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int a : arr){
            sum = sum +a;
        }
        System.out.println(sum);
    }
}
    */

//-------------------Example :- Find the maximum nad minmum element in an array------------
/*
Declare arr : Array[4] of Integer
Declare max : Integer
Declare min : Integer
set max = a[0]
set min = a[0]
ser
for i = 0 to 4
    read arr[i]
end for
for i = 0 to 4:
    if max > a[i] Than
        max=a[i]
    end if
    if min<a[i] Than
        min=[i]
    end if
end for 
Print max ,min
 */
import  java.util.*;
class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        for(int i =0 ; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int min =arr[0];
        int max =arr[0];
        for(int a : arr){
            if (a<min){
                min=a;
            }
            if (a>max){
                max =a;
            }
        }
        System.out.println("min value in an array = "+min+" \n max value in an array = " +max);
    }
}

// ========================= End ARRAY ========================
