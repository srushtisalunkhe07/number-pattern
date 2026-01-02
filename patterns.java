class B{
public static void main(String[]args){
System.out.println("*");
System.out.println();

//*****
for(int i=1;i<=5;i++){
System.out.print("*");
}
System.out.println();
System.out.println();

//*
//*
//*
//*
//*

for(int i=1;i<=5;i++){
System.out.println("*");
}
System.out.println();

for(int i=1;i<=3;i++){
for(int s=1;s<=i;s++){
System.out.print("*");
}
System.out.println(" ");
}
for(int j=1;j<=2;j++){
for(int p=2;p>=j;p--){
System.out.print("*");
}
System.out.println(" ");
}
System.out.println();

    //*
   //**
  //***
 //****
//*****

int sum=0;
for(int a=1;a<=5;a++){
for(int b=1;b<=5;b++){
sum=a+b;
if(sum>=6){
System.out.print("*");
}else{
System.out.print(" ");
}
}
System.out.println();
}
System.out.println();

//*****
 //****
  //***
   //**
    //*


for(int i=1;i<=5;i++){
for(int j=1;j<=5;j++){
if(i==j||i<j){
System.out.print("*");
}else{
System.out.print(" ");
}
}
System.out.println();
}

//*
//**
//***
//****
//*****

for(int i=1;i<=5;i++){
for(int j=1;j<=i;j++){
System.out.print("*");
}
System.out.println();
}
System.out.println();

//*****
//****
//***
//**
//*

for(int i=1;i<=5;i++){
for(int j=5;j>=i;j--){
System.out.print("*");
}
System.out.println();
}
System.out.println();

//*
//**
//***
//****
//*****
//****
//***
//**
//*

for(int i=1;i<=5;i++){
for(int a=1;a<=i;a++){
System.out.print("*");
}
System.out.println();
}
for(int j=1;j<=4;j++){
for(int b=4;b>=j;b--){
System.out.print("*");
}
System.out.println();
}
System.out.println();

  //*
 //***
//*****
 //***
  //*

//1
//3
//5
//3
//1

for(int i=1;i<=3;i++){
for(int a=1;a<=3-i;a++){
System.out.print(" ");
}
for(int b=1;b<=2*i-1;b++){
System.out.print("*");
}
System.out.println();
}
for(int j=2;j>=1;j--){
for(int c=1;c<=3-j;c++){
System.out.print(" ");
}
for(int d=1;d<=2*j-1;d++){
System.out.print("*");
}
System.out.println();
}
System.out.println();
//* * * * *
//*       *
//*       *
//*       *
//* * * * *

int m=5;
for(int i=1;i<=5;i++){
for(int j=1;j<=5;j++){
if(i==1||j==1||i==m||j==m){
System.out.print("*");
}else{
System.out.print(" ");
}
}
System.out.println();
}
System.out.println();

//*
//**
//* *
//*  *
//*****

int k=5;
int n=1;
for(int i=1;i<=5;i++){
for(int j=1;j<=5;j++){
if(i==j||i==k||j==n){
System.out.print("*");
}else{
System.out.print(" ");
}
}
System.out.println();
}
System.out.println();

//*****
//  *
//  *
//  *
//  *

int x=1;
int y=3;
for(int i=1;i<=5;i++){
for(int j=1;j<=5;j++){
if(i==x||j==y){
System.out.print("*");
}else{
System.out.print(" ");
}
}
System.out.println();
}
System.out.println();

//*     *
// *   *
//   *
// *   *
//*     *
int add=0; 
for(int i=1;i<=5;i++){
for(int j=1;j<=5;j++){
add=i+j;
if(i==j||add==6){
System.out.print("*");
}else{
System.out.print(" ");
}
}
System.out.println();
}
System.out.println();


}
}
