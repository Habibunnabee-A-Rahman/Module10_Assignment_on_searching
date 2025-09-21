/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package question2;

import java.util.Scanner;

/**
 *
 * @author himal
 */
public class Question2 {

    /**
     * @param args the command line arguments
     */
    static int burgerFloor(int [] arr,int x){
        int left = 0;
        int right = arr.length-1;
        int burger_index = -1;
        while(left<=right){
            int mid = left+(right-left)/2;
            
            if(arr[mid]==x){
                return mid;
            }else{
                if(arr[mid]<x){
                    if(burger_index>-1){
                        if(arr[mid]<arr[burger_index]){
                            burger_index = mid;
                        }
                    }else{
                        burger_index = mid;
                    }
                    
                }
            }
            
            if(arr[mid]>=arr[left]){
                if(x<arr[mid] && x>=arr[left]){
                    right = mid-1;
                }else{
                    left = mid+1;
                }
            }else{
                if(x>arr[mid] && x<=arr[right]){
                    left = mid+1;
                }else{
                    right = mid -1;
                }
            }
            
            
        }
        return burger_index;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan =new Scanner(System.in);
        System.out.println("Enter the size of Burger Menu:");
        int n = scan.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Prices of Burgers:");
        for(int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        System.out.println("Enter the Customer Budget:");
        int x = scan.nextInt();
        System.out.println(arr[burgerFloor(arr,x)]);
    }
    
}
