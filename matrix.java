import java.util.*;
class TwoD{
public static void main(String[]args){
Scanner s=new Scanner(Sytem.in);
int row,col;
System.out.println("enter row size:");
row=s. nextInt();
System.out.println("enter column size:");
col=s.nextInt();
int[][]arr=new int[row][col];
for(i=0;i<arr.length;i++){
for(j=0;j<arr.length;j++){
a[i][j]=s.nextInt();
}
}
System.out.println("enter row size:");
row=s.nextInt();
System.out.println("enter column size:");
col=s.nextInt();
int[][]arr1=new int[row][col];
for(i=0;i<arr1.length;i++){
for(j=0;j<arr1.length;j++){
a[i][j]=s.nextInt();
}
}
System.out.println("array1 elements are:");
for(i=0;i<arr.length;i++){
for(j=0;j<arr.length;j++){
System.out.println(arr[i][j]+" ");
}
}
System.out.println();
System.out.println("array2 elements are:");
for(i=0;i<arr.length; i++){
for(j=0;j<arr.length;j++){
System.out. println(arr[i][j]+" ");
}
}
System.out.println();
if(arr[0].length!=arr1.length){
System.out.println("matrix multipilication not possible:");
else {
int[][]product=new int[arr.length][arr[0].length];
for(int i=0;i<arr.length;i++){
for( int j=0;j<arr.length;j++){
product [i][j]=0;
for(int k=0; k<arr[a].length;k++){
product[i][j]+=arr[i][k]*arr[k][j];
}
}
}
System.out.println("product of array1 and array2 is:");
for(int i=0;i<product.length;i++){
for(int j=0;j<product[o].length;j++){
System.out.println(product[i][j]+ " ");
}
System.out.println();
}
s.close();
}
}
}
  


