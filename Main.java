// import java.util.*;

// class Main{

//     public static void main(String[]args){

//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter a number : ");
    
//     int num = sc.nextInt();

//     int temp = num;
//     int sum = 0;

//     while(temp>0){
//         int digit = temp % 10; 
//         sum += digit;
//         temp /=10;
//     }

//     System.out.println(" sum of digit " + num + " is : " + sum);
    
// }


import java.util.*;

class Main{

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println(" Enter a number : ");

    int num = sc.nextInt();

    int temp = num;
    int sum = 0;

    while(temp > 0){
        int digit = temp % 10;
        if(temp % 2 == 0 ){
            sum += digit;
        }
        temp = temp / 10;
    }

    System.out.println(" sum of even digit " + num  + " is : " + sum);
    
    }
}
