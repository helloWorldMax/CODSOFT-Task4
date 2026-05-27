import java.util.Scanner;

public class Codsoft4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose base currency and target currency:");
        System.out.print("Lets select base currency first, Choose 1 for indian rupees, 2 for american dolor, 3 for europian euro, 4 for japanese yen, 5 for chinese yuan:");
        int b = sc.nextInt();
        System.out.print("Now lets select target currency, Choose 1 for indian rupees, 2 for american dolor, 3 for europian euro, 4 for japanese yen, 5 for chinese yuan:");
        int t = sc.nextInt();
        System.out.print("Enter the base amount:");
        double B_Amount = sc.nextInt();
        double T_Amount = 0;
        if(b==1&&t==2){
            T_Amount += B_Amount*0.010;
            System.out.print("Target Amount:"+T_Amount+"$");
        }
        else if(b==1&&t==3){
            T_Amount += B_Amount*0.0090;
            System.out.print("Target Amount:"+T_Amount+"Euro");
        }
        else if(b==1&&t==4){
            T_Amount += B_Amount*1.66;
            System.out.print("Target Amount:"+T_Amount+"Yen");
        }
        else if(b==1&&t==5){
            T_Amount += B_Amount*0.071;
            System.out.print("Target Amount:"+T_Amount+"Yuan");
        }

        else if(b==2&&t==1){
            T_Amount += B_Amount*95.69;
            System.out.print("Target Amount:"+T_Amount+"₹");
        }
        else if(b==2&&t==3){
            T_Amount += B_Amount*0.86;
            System.out.print("Target Amount:"+T_Amount+"Euro");
        }
        else if(b==2&&t==4){
            T_Amount += B_Amount*159.34;
            System.out.print("Target Amount:"+T_Amount+"Yen");
        }
        else if(b==2&&t==5){
            T_Amount += B_Amount*6.79;
            System.out.print("Target Amount:"+T_Amount+"Yuan");
        }

        else if(b==3&&t==1){
            T_Amount += B_Amount*111.40;
            System.out.print("Target Amount:"+T_Amount+"₹");
        }
        else if(b==3&&t==2){
            T_Amount += B_Amount*1.16;
            System.out.print("Target Amount:"+T_Amount+"$");
        }
        else if(b==3&&t==4){
            T_Amount += B_Amount*185.55;
            System.out.print("Target Amount:"+T_Amount+"Yen");
        }
        else if(b==3&&t==5){
            T_Amount += B_Amount*7.90;
            System.out.print("Target Amount:"+T_Amount+"Yuan");
        }

        else if(b==4&&t==1){
            T_Amount += B_Amount*0.60;
            System.out.print("Target Amount:"+T_Amount+"₹");
        }
        else if(b==4&&t==2){
            T_Amount += B_Amount*0.0063;
            System.out.print("Target Amount:"+T_Amount+"$");
        }
        else if(b==4&&t==3){
            T_Amount += B_Amount*0.0054;
            System.out.print("Target Amount:"+T_Amount+"Euro");
        }
        else if(b==4&&t==5){
            T_Amount += B_Amount*0.043;
            System.out.print("Target Amount:"+T_Amount+"Yuan");
        }

        else if(b==5&&t==1){
            T_Amount += B_Amount*14.10;
            System.out.print("Target Amount:"+T_Amount+"₹");
        }
        else if(b==5&&t==2){
            T_Amount += B_Amount*0.15;
            System.out.print("Target Amount:"+T_Amount+"$");
        }
        else if(b==5&&t==3){
            T_Amount += B_Amount*0.13;
            System.out.print("Target Amount:"+T_Amount+"Euro");
        }
        else if(b==5&&t==4){
            T_Amount += B_Amount*23.48;
            System.out.print("Target Amount:"+T_Amount+"Yen");
        }
        else{
            System.out.print("Target Amount:"+B_Amount);
        }
    }
}