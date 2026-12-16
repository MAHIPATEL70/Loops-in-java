public class Demo12 {
    public static void main(String[] args) {
    // we can  also declare i outside the for loop.
    //    int i; for(i =1; i <= 10; i++) , like this.

        //  for(int i = 1; i <= 10; i++) {
        //     System.out.println(i);
        // } 

        //  for(int i = 10; i >= 1; i--) {
        //     System.out.println(i);
        // } 

        // for(int i = 1, j = 1, k = 1; i <= 10; i++, j+=2, k*=3) {
        //     System.out.println(i * j * k);
        // } 

        //  for(int i = 1, j = 1; i <= 10 && j <= 5; i++, j++) {
        //     System.out.println(i * j);
        // } 

        //  boolean b = true;
        //    for(int i = 1; b == true; i++) {
        //     System.out.println(i);
        //     if(i == 10) {
        //         b = false;
        //     }
        // }
         

        // Nasted for loop 

    //   for (int i = 1; i <= 5; i++) {
    //         for(int j = 1; j <= 5; j++) {
    //             System.out.println(j);
    //         }
    //         System.out.println(i);
    //     } 

    //    for(int i = 1; i <= 5; i++) {
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }   
        
    // Jump Statements in Java -->  break, continue
    // break -->

    // for(int i = 1; i <= 10; i++) {
    //     if(i == 5) {
    //         break;
    //     }
    //     System.out.println(i);
    // } 

    //  for(int i = 1; i <= 10; i++) {
    //         System.out.println(i);
    //         if(i > 5) {
    //             break;
    //         }
    //     } 

    //  boolean b = false;
    // for(int i = 1; i <= 10; i++) {
    //     System.out.println(i);
    //     if(b == true) {
    //         break;
    //     }
    // } 

 // whether the number is prime or not?

//    int num = 7;
//    int i;
//   //  2, 3, 4, 5, 6, 7, 8

//     for (i = 2; i < num; i++) {
//         if(num % i == 0) {
//             System.out.println("Not a prime number");
//             break;
//         }
//     }
//     if (i == num) {
//      System.out.println("Prime number");
//   } 

//     // continue -->

//    for(int i = 1; i <= 10; i++) {
//         if(i % 2 != 0) {
//             System.out.println(i);
//         }
//     } 

//     for(int i = 1; i <= 10; i++) {
//         if(i % 2 == 0) {
//             continue;
//         }
//         System.out.println(i);
//     } 

//     // Break  in nasted loops
    //  for  (int i = 1; i <= 10; i++) {
    //     for (int j = 1; j <= i; j++) {
    //         System.out.print("* ");
    //         if(j >= 5) {
    //             break;
    //         }
    //     } 
    //     System.out.println();
    // } 

    // Continue in nasted loops
    //  for (int i = 1; i <= 10; i++) {
    //     for (int j = 1; j <= i; j++) {
    //          System.out.print("* ");
    //         if(j >= 5) {
    //             continue;
    //         }
    //     } 
    //     System.out.println();
    // } 

    //Labels 
    //  outer: for (int i = 1; i <= 10; i++) { // Outer ka name kuch bhi ho sakta h 
    //      inner: for (int j = 1; j <= i; j++) { // Inner ka name kuch bhi ho sakta h
    //          System.out.print("* ");
    //         if(j >= 5) {
    //             continue outer;
    //         }
    //     } 
    //     System.out.println();
    // } 

    // Code block
    // first : {
    //      second : {
    //         third : {
    //             System.out.println("Hello");
    //             break first;
    //         }
    //      } 
    //   } 
   }
 }
