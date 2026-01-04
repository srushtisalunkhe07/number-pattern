//1
//22
//333
//4444
//55555

class Demo{
public static void main(String[]args){
for(int i=1;i<=5;i++){
for(int j=1;j<=i;j++){
System.out.print(i);
}
System.out.println();
}
System.out.println();


//1
//12
//123
//1234
//12345

for(int i=1;i<=5;i++){
for(int j=1;j<=i;j++){
System.out.print(j);
}
System.out.println();
}
System.out.println();

//1
//23
//456
//78910

int count=1;
for(int i=1;i<=4;i++){
for(int j=1;j<=i;j++){
System.out.print(count);
count++;
}
System.out.println();
}
System.out.println();

//5
//54
//543
//5432
//54321

for(int i=5;i>=1;i--){
for(int j=5;j>=i;j--){
System.out.print(j);
}
System.out.println();
}
System.out.println();

//1
//01
//101
//0101
//10101

for(int i=1;i<=5;i++){
for(int j=1;j<=i;j++){
if((i+j)%2==0){
System.out.print("1");
}else{
System.out.print("0");
}
}
System.out.println();
}
System.out.println();

//1
//22
//333
//4444
//333
//22
//1

for(int i=1;i<=4;i++){
for(int a=1;a<=i;a++){
System.out.print(i);
}
System.out.println();
}
for(int j=3;j>=1;j--){
for(int b=1;b<=j;b++){
System.out.print(j);
}
System.out.println();
}
System.out.println();

//12345
//2345
//345
//45
//5
for(int i=1;i<=5;i++){
for(int j=i;j<=5;j++){
System.out.print(j);
}
System.out.println();
}
System.out.println();

//54321
//4321
//321
//21
//1

for(int i=5;i>=1;i--){
for(int j=i;j>=1;j--){
System.out.print(j);
}
System.out.println();
}
System.out.println();

//1
//2 4
//3 6 9
//4 8 12 16
for(int i=1;i<=4;i++){
for(int j=1;j<=i;j++){
System.out.print(j*i+" ");
}
System.out.println();
}
System.out.println();

//1
//2 3 
//4 5 6
//7 8 9 10
//9 8 7
//6 5
//4
int counts=1;
int less=9;
for(int i=1;i<=4;i++){
for(int a=1;a<=i;a++){
System.out.print(counts+" ");
counts++;
}
System.out.println();
}
for(int j=1;j<=3;j++){
for(int b=3;b>=j;b--){
System.out.print(less+" ");
less--;
}
System.out.println();
}
System.out.println();

//1
//4 9
//16 25 36
int c=1;
for(int i=1;i<=3;i++){
for(int j=1;j<=i;j++){
System.out.print(c*c+" ");
c++;
}
System.out.println();
}
System.out.println();

//1
//3 5
//7 9 11
int a=1;
for(int i=1;i<=3;i++){
for(int j=1;j<=i;j++){
System.out.print(a+" ");
a=a+2;
}
System.out.println();
}
System.out.println();

//1
//23
//456
//543
//21
int t=1;
int y=5;
for(int i=1;i<=3;i++){
for(int s=1;s<=i;s++){
System.out.print(t);
t++;
}
System.out.println();
}
for(int j=3;j>=1;j--){
for(int d=1;d<=j;d++){
System.out.print(y);
y--;
}
System.out.println();
}
System.out.println();

//1
//4 9
//16 25 36
//49 64 81 100
int k=1;
for(int i=1;i<=4;i++){
for(int j=1;j<=i;j++){
System.out.print(k*k+" ");
k++;
}
System.out.println();
}
System.out.println();

}
}