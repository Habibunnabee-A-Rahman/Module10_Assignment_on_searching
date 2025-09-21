/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package question1;

import java.util.Scanner;

/**
 *
 * @author himal
 */
public class Question1 {

    /**
     * @param args the command line arguments
     */
    
    static int findTreasure(int [] arr,int x){
        int left = 0;
        int right = arr.length-1;
        
        while(left<=right){
            int mid = left+(right-left)/2;
            
            if(arr[mid]==x){
                return mid;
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
        return -1;
    }
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan =new Scanner(System.in);
        System.out.println("Enter the size of the Ancient array:");
        int n = scan.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Ancient array:");
        for(int i=0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        System.out.println("Enter the target:");
        int x = scan.nextInt();
        System.out.println("output: "+findTreasure(arr,x));
        
        
    }
    
}
