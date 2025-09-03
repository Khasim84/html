// program to get default values
// class primitivedatatypes{
//     int a;
//     float b;
//     boolean c;
//     byte d;
//     void getDetails()
//     {
//         System.out.println("default value"+a);
//         System.out.println("default value"+b);
//         System.out.println("default value"+c);
//         System.out.println("default value"+d);
//     }
//     public static void main(String args[])
//     {
//         primitivedatatypes p=new primitivedatatypes();
//         p.getDetails();
//     }
// }

// program to get quadratic roots
// class Quadratic
// {
//     double r1,r2;
//     int d;
//     void getDetails(int a,int b,int c)
//     {
//         d=(b*b)-(4*a*c);
//         r1=(-b+Math.sqrt(d)/2*a);
//         r2=(-b-Math.sqrt(d)/2*a);
//         if(d>0)
//         {
//             System.out.println("roots are real and distinct");
//             System.out.println("root1= "+r1);
//             System.out.println("root2= "+r2);
//         }
//         else if (d==0)
//         {
//             System.out.println("roots are equal");
//             System.out.println("root1= "+r1);
//             System.out.println("root2= "+r2);
//         }
//         else
//         {
//             System.out.println("roots are imaginary");
//         }
        
//     }
//     public static void main(String args[])
//     {
//         Quadratic q=new Quadratic();
//         q.getDetails(1,-5,4);
//     }
// }

//program to perform sum
// class add
// {
//     int sum(int a,int b)
//     {
//         return a+b;
//     }
//     public static void main(String args[])
//     {
//         add a=new add();
//         System.out.println("sum of the numbers= "+a.sum(10,12));
//     }
// }

//comand line sum
// class adder
// {
//     int sum(int a,int b)
//     {
//         return a+b;
//     }
//     public static void main(String args[])
//     {
//       String[] fixedArgs={"10","20"};
//       int n1=Integer.parseInt(fixedArgs[1]);
//       int n2=Integer.parseInt(fixedArgs[2]);
//         adder a=new adder();
//         int result=a.sum(n1,n2);
//         System.out.println("sum of the numbers"+result);
//     }
// }
// search mechanism
// import java.util.Scanner;
// class search
// {
//     public static void main(String args[])
//     {
//         int[] arr={10,20,30,40,50};
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter the key value");
//         int key=sc.nextInt();
//         for(int i=0;i<arr.length;i++)
//         {
//             if(key==arr[i])
//             {
//                 System.out.println("key is found at index= "+i);
//                 return;
//             }
//         }
//                 System.out.println("key is not found");
//     }
// }

//bubble sort
// class bubblesort
// {
//     public static void main(String args[])
//     {
//         int[] arr={10,34,56,2,3,1};
//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<(arr.length-1);j++)
//             {
//                 if(arr[j]>arr[j+1])
//                 {
//                     int temp=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                 }
//             }
//         }
//         System.out.println("sorted list");
//         for(int i=0;i<arr.length;i++)
//         {
//             System.out.print(" "+arr[i]);
//         }
//     }
// }

// methods
// class students
// {
//     int rollno;
//     String name;
//     void setDetails(int a,String b)
//     {
//         rollno=a;
//         name=b;
//     }
//     void getDetails()
//     {
//         System.out.println("roll number= "+rollno);
//         System.out.println("Student name= "+name); 
//     }
//     public static void main(String args[])
//     {
//         students s=new students();
//         s.setDetails(10,"khasim");
//         s.getDetails();
//     }
// }





//Arrays
// import java.util.Arrays;
// class Array{
//     public static void main(String[] args){
//     int[][] arr={{1,2,3},{1,2,3,},{1,2,3}};
//     for(int i=0;i<arr.length;i++)
//     {
//         System.out.println(Arrays.toString(arr[i]));
//     }
//     }
// }
// import java.util.Scanner;
// import java.util.Arrays;
// class Array
// {
//     public static void main(String args[])
//     {
//         Scanner sc=new Scanner(System.in);
//         int[][] arr=new int[2][3];
//         for(int i=0;i<2;i++){
//             for(int j=0;j<3;j++){
//                 arr[i][j]=sc.nextInt();
//             }
//         }
//         for(int i=0;i<2;i++){
//             for(int j=0;j<3;j++){
//                 System.out.print(arr[i][j]+" ");
//             }
//         System.out.println();
//         }
//     }
// }
import java.util.Arrays;
class Array{
    public static void main(String args[])
    {
        int[] arr={1,4,7,2,3,9};
        Arrays.sort(arr);
        System.out.println("Sorted array"+Arrays.toString(arr));
        System.out.println("binary search "+Arrays.binarySearch(arr,4));
        int[] arrr=new int[5];
        Arrays.fill(arrr,7);
        System.out.println(Arrays.toString(arrr));
        int[] copy1=Arrays.copyOf(arr,arr.length);
        System.out.println(Arrays.toString(copy1));
    }
}























