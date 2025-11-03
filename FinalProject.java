/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.finalproject;

import java.util.Scanner;

/**
 *
 * @author Dell
 */
 public class FinalProject {

    static void order(){
        System.out.println("*****************************************");
        System.out.println("============FOOD MENU==============");
        System.out.println("*****************************************");
        System.out.println("\t1.PIZZA       \tRs.1000");
        System.out.println("\t2.BURGER      \tRs.300");
        System.out.println("\t3.SANDWICH    \tRs.250");
        System.out.println("\t4.ICECREAM    \tRs.200");
        System.out.println("\t5.CAKE        \tRs.100");
        System.out.println("*****************************************");
    System.out.println("=======================================");
    System.out.println("*******************************************");

        Scanner sc=new Scanner(System.in);
int n,m,l,d,r;
String p;
System.out.println("HOW MANY ITEMS YOU WANT TO ORDER?:");
n=sc.nextInt();
String arr[]=new String[n];
String arr2[]=new String[n+1];

for (int i=0;i<n;i++){
System.out.print("ENTER THE ITEMS:");
    arr[i]=sc.next();}


System.out.println("IF YOU WANT TO ADD MORE ITEM PRESS 1 : ");
System.out.println("IF YOU WANT TO DELETE MORE ITEM PRESS 2 : ");
System.out.println("IF YOU NOT PRESS 3: ");
int b=sc.nextInt();
switch (b){
    case 1:
        System.out.print("ENTER INDEX OF ITEM YOU WANT TO ADD ON YOUR ORDER LIST:");
m=sc.nextInt();
System.out.print("ENTER NEW ITEM YOU  WANT TO ADD ON YOUR ORDER LIST:");
p=sc.next();
for(int i=0;i<n+1;i++){
    if(i<m){
        arr2[i]=arr[i];}
    else if(i==m){
        arr2[i]=p;
    }
    else{
        arr2[i]=arr[i-1];
    }
}

System.out.println("YOU ORDERED: ");
for (int i=0;i<n+1;i++){
System.out.println(arr2[i]);}

int sum=0;
System.out.println("ENTER THE NO OF BILL OF ITEMS YOU CHOOSE:");
d=sc.nextInt();
int s1[]=new int[d+1];
System.out.println("ENTER THE BILL OF ITEMS BY THE MENU BAR");
for (int i=0;i<d;i++){
    s1[i]=sc.nextInt();
    sum=sum+s1[i];
}
System.out.println("\t"+"FINAL ITEMS LIST"+"\t"+"YOUR  BILL");
        for(int i=0; i<n+1; i++){
		System.out.println("\t\t"+"|"+arr2[i]+"\t\t"+"|"+s1[i]);}
        System.out.println("YOUR TOTAL BILL IS:"+sum);
    break;
    case 2:
        System.out.println("ENTER THE INDEX YOU WANT TO DELETE:");
m=sc.nextInt();
n=arr.length;
for(int i=m; i<n-1; i++){
    arr[i]=arr[i+1];
}
System.out.println("ORDER ARE: ");
for(int i=0; i<n-1; i++){
    System.out.println(arr[i]);
}

sum=0;
System.out.println("ENTER THE NO OF BILL OF ITEMS YOU CHOOSE:");
d=sc.nextInt();
int s2[]=new int[d+1];
System.out.println("ENTER THE BILL OF ITEMS BY THE MENU BAR");
for (int i=0;i<d;i++){
    s2[i]=sc.nextInt();
    sum=sum+s2[i];
}
System.out.println("\t"+"FINAL ITEMS LIST"+"\t"+"YOUR  BILL");
        for(int i=0; i<n-1; i++){
		System.out.println("\t\t"+"|"+arr[i]+"\t\t"+"|"+s2[i]);}
        System.out.println("YOUR TOTAL BILL IS:"+sum);

break;
    case 3 :
System.out.println("YOU ORDERED: ");
for (int i=0;i<n;i++){
System.out.println(arr[i]);}
sum=0;
System.out.println("ENTER THE NO OF BILL OF ITEMS YOU CHOOSE:");
d=sc.nextInt();
int s3[]=new int[d+1];
System.out.println("ENTER THE BILL OF ITEMS BY THE MENU BAR");
for (int i=0;i<d;i++){
    s3[i]=sc.nextInt();
    sum=sum+s3[i];
}
System.out.println("\t"+"FINAL ITEMS LIST"+"\t"+"YOUR  BILL");
        for(int i=0; i<n; i++){
		System.out.println("\t\t"+"|"+arr[i]+"\t\t"+"|"+s3[i]);}
        System.out.println("YOUR TOTAL BILL IS:"+sum);

}}
    static void employee(){
        System.out.println("*******************************************");
        System.out.println("\t\t============Employee Information=========");
        System.out.println("*******************************************");
        int n,m,f;
        String p,z;
        int som=500000;
	int w=5;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter no. of Element: ");
        n=sc.nextInt();
        String []a= new String[n];
         String []b= new String[n+1];
         int h[]=new int[n];
         int k[]=new int[n+1];
         String l[]=new String[n+1];
	String o[]=new String[n];
        int u[]=new int[n];
         int v[]=new int[n+1];
        for(int i=0; i<n; i++){
            System.out.print("Enter Name "+i+" of employees :");
            a[i]=sc.next();
            System.out.print("Enter their id: ");
	h[i]=sc.nextInt();
	System.out.print("Enter their Description: ");
	o[i]=sc.next();
	System.out.print("Enter the working days of "+o[i]+":");
	u[i]=sc.nextInt();
	if(u[i]<5 || u[i]==5){
		u[i]=som-(1000*(5-u[i]));
	System.out.println("The salary of "+o[i]+" "+u[i]);
        }}
        System.out.print("Enter index of new value to be inserted: ");
        m=sc.nextInt();
        System.out.print("Enter Name of employees :");
            p=sc.next();
            System.out.print("Enter their id: ");
	f=sc.nextInt();
	System.out.print("Enter their Description: ");
	z=sc.next();
        System.out.print("Enter the working days of "+z+": ");
	int e=sc.nextInt();
        if(e<5 || e==5){
		int d=som-(1000*(5-e));
        System.out.println("The salary of "+z+" "+d);
        for(int i=0; i<n+1; i++){
            if(i<m){
                b[i]=a[i];
                k[i]=h[i];
                l[i]=o[i];
                v[i]=u[i];
            }
            else if(i==m){
               b[i]=p;
               k[i]=f;
               l[i]=z;
               v[i]=d;
            }
            else{
                b[i]=a[i-1];
                k[i]=h[i-1];
                l[i]=o[i-1];
                v[i]=u[i-1];
            } }
        System.out.println("Employee Name"+"\t"+"Employee id"+"\t"+"Description"+"\t"+"Salary");
        for(int j=0; j<=n; j++){
		System.out.println(b[j]+"\t\t"+k[j]+"\t\t"+l[j]+"\t\t"+v[j]);
        }}}
    static void Inventory() {
        //Declaring variables of Items that we have.
        int inv_pizza,inv_burger,inv_sandwich,inv_icecream,inv_cake;
        //Declaring variables of items that we gonna sell
        int sell_pizza=0,sell_burger=0,sell_sandwich=0,sell_icecream=0,sell_cake=0;
        int q,choice,p=0,b=0,s=0,i=0,c=0; 
        Scanner sc = new Scanner(System.in);
        System.out.println("*******************************************");
        System.out.println("================ STOCKS ==================");
        System.out.println("********************************************\n");
        System.out.println("How many stocks of pizza do we have in inventory?: ");
        inv_pizza = sc.nextInt();
        System.out.println("How many stocks of burger do we have in inventory?: ");
        inv_burger = sc.nextInt();
        System.out.println("How many stocks of sandwich do we have in inventory?: ");
        inv_sandwich = sc.nextInt();
        System.out.println("How many stocks of icecream do we have in inventory?: ");
        inv_icecream = sc.nextInt();
        System.out.println("How many stocks of cake do we have in inventory?: ");
        inv_cake = sc.nextInt();
        int exit;
        do{
        System.out.print("Control Panel\n1. Pizza\n2. Burger\n3. Sandwich\n4. Icream\n5. Cake\n6. Details\n");
        System.out.print("In which section do you want to select? : ");
        choice=sc.nextInt();
        System.out.println();
        switch(choice){
            case 1:
            System.out.println("How many pizzas do we have sold today?");
            q=sc.nextInt();
            if(inv_pizza-sell_pizza>=q){
                sell_pizza += q;
                p+=q*1000;
                System.out.print(q+" Pizza sold today!\n\n");
            }
            else
                System.out.print(inv_pizza-sell_pizza+ "pizza remaining in inventory");
            break;
            case 2:
            System.out.println("How many burgers do we have sold today?");
            q=sc.nextInt();
            if(inv_burger-sell_burger>=q){
                sell_burger += q;
                b+=q*300;
                System.out.print(q+" Burger sold!\n\n");
            }
            else
                System.out.print(inv_burger-sell_burger+ "burger remaining in inventory");
            break;
            case 3:
            System.out.println("How many sanwiches do we have sold today?");
            q=sc.nextInt();
            if(inv_sandwich-sell_sandwich>=q){
                sell_sandwich += q;
                s+=q*250;
                System.out.print(q+" sandwich sold!\n\n");
            }
            else
                System.out.print(inv_sandwich-sell_sandwich+ "sandwich remaining in inventory");
            break;
            case 4:
            System.out.println("How many icecream do we have sold today?");
            q=sc.nextInt();
            if(inv_icecream-sell_icecream>=q){
                sell_icecream += q;
                i+=q*200;
                System.out.print(q+" icecream sold!\n\n");
            }
            else
                System.out.print(inv_icecream-sell_icecream+ "icecream remaining in inventory");
            break;
            case 5:
            System.out.println("How many cake do we have sold today?");
            q=sc.nextInt();
            if(inv_cake-sell_cake>=q){
                sell_cake += q;
                c+=q*100;
                System.out.print(q+" cake sold!\n\n");
            }
            else
                System.out.print(inv_cake-sell_cake+ "cake remaining in inventory");
            break;
            case 6:
                System.out.println("*********************************************");
                System.out.println("            "+"\'DETAILS PANEL\'"+"           ");
                System.out.println("*********************************************");
                System.out.println("Pizzas we had in our inventory: "+inv_pizza);
                System.out.println("Pizzas we sold: "+sell_pizza);
                System.out.println("Pizzas remaining in inventory: "+(inv_pizza-sell_pizza));
                System.out.println("Total sells of Pizza: "+p+"\n\n");
                
                System.out.println("Burger we had in our inventory: "+inv_burger);
                System.out.println("Burger we sold: "+sell_burger);
                System.out.println("Burger remaining in inventory: "+(inv_burger-sell_burger));
                System.out.println("Total sells of Burger: "+b+"\n\n");
                
                System.out.println("Sanwiches we had in our inventory: "+inv_sandwich);
                System.out.println("Sanwiches we sold: "+sell_sandwich);
                System.out.println("Sanwiches remaining in inventory: "+(inv_sandwich-sell_sandwich));
                System.out.println("Total sells of Sanwiches: "+s+"\n\n");
                
                System.out.println("Icecreams we had in our inventory: "+inv_icecream);
                System.out.println("Icecreams we sold: "+sell_icecream);
                System.out.println("Icecreams remaining in inventory: "+(inv_icecream-sell_icecream));
                System.out.println("Total sells of Icecreams: "+i+"\n\n");
                
                System.out.println("Cakes we had in our inventory: "+inv_cake);
                System.out.println("Cakes we sold: "+sell_cake);
                System.out.println("Cakes remaining in inventory: "+(inv_cake-sell_cake));
                System.out.println("Total sells of Cakes: "+c+"\n\n");
                
                System.out.print("Total sells in a day: "+(p+b+s+i+c)+"\n\n");
                break;
        }
        System.out.print("Enter '0' to go on control panel or enter anything to exit : ");
        exit=sc.nextInt();
        }
        while(exit==0);
        
    }
    public static void main(String[] args) {
    
    System.out.println("*****************************************************");
    System.out.println("===========WELCOME TO OUR RESTAURANT================");
    System.out.println("*****************************************************");
        System.out.println("1. Food Ordering\n2. Restaurant inventory \n3. Employee Information\n");
        System.out.println("Which option do you want to choose?\n");
        int b;
       Scanner sc = new Scanner(System.in);
       FinalProject q = new FinalProject();
       int l;
       do{
           System.out.println("PRESS 1 FOR Food Ordering");
           System.out.println("PRESS 2 FOR Restaurant inventory");
           System.out.println("PRESS 3 FOR Employee Information");
           System.out.println("Enter your Choice: ");
           b=sc.nextInt();
           switch (b){
               case 1:
                   q.order();
                   break;
               case 2:
                   q.Inventory();
                   break;
               case 3:
                   q.employee();
                   break;
               
           }
           System.out.println("Enter 0 to go to Main Menu.");
           System.out.println("Enter any key to exit.");
           l=sc.nextInt();
       }
       while(l==0);
       System.out.println("Exit Successfully ");
}
}