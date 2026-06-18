

package com.mycompany.mavenproject3;

import java.util.HashMap;
import java.util.Scanner;


public class Dictionary {

    public static void main(String[] args) {
        HashMap <String,String> map = new HashMap <>();
        Scanner s = new Scanner (System.in);
        int choice;
        do{
        System.out.println("========Dictionary=======");
        System.out.println("------------------------------------------");
        System.out.println("Enter 1 Add a new word and meaning");
        System.out.println("Enter 2 Seacrh for a word");
        System.out.println("Enter 3 Update the meaning of a word");
        System.out.println("Enter 4 Remove a word");
        System.out.println("Enter 5 Display all words and meaning");
        System.out.println("Enter 6 to Exit ");
        System.out.println("Enter choice:");
        choice = s.nextInt();
        s.nextLine();
        
        switch (choice){
            case 1:
                System.out.println("Enter Word:");
                String word = s.nextLine();
                
                System.out.println("Enter Meaning:");
                String meaning = s.nextLine();
                
                map.put(word, meaning);
                System.out.println("Word and Meaning Successfully!");
            break;
            case 2:
                System.out.println("Search Word:");
                word = s.nextLine();
                
                if(map.containsKey(word)){
                    System.out.println("Word:"+ map.get(word));
                }
                else{
                    System.out.println("Word not Found!");
                }
            break;
            case 3:
                System.out.println("Update meaning of word:");
                word = s.nextLine();
                
                if(map.containsKey(word)){
                    System.out.println("Enter new Meaning:");
                    meaning = s.nextLine();
                    
                    map.put(word, meaning);
                    System.out.println("Meaning Added Successfully");
                }
                else{
                    System.out.println("Not updated!");
                }
            break;
            case 4:
                System.out.println("Enter word to Remove:");
                word = s.nextLine();
                
                if(map.containsKey(word)){
                    map.remove(word);
                    System.out.println("Word Removed");
                }
                else{
                    System.out.println("Not Found!");
                }
            break;
            case 5:
                System.out.println("Display all Words and Meaning");
                
                if(map.isEmpty()){
                    System.out.println("Dictionary is Empty");
                    
                }else{
                    for(String key : map.keySet()){
                    System.out.println(key +"-" + map.get(key));
                }
                }
            break;
            case 6:
                System.out.println("Exiting program....");
            break;
                }
    }while(choice!=6);
        
        s.close();
    }
}
    
