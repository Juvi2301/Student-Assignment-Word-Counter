/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class Counting {
          public int countWords(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        
        // Split the text by spaces or multiple spaces
        String[] words = text.trim().split("\\s+");
        
        int validWordCount = 0;

        // Loop through each word and count only valid words (words with alphanumeric characters)
        for (String word : words) {
            if (word.matches(".*[a-zA-Z0-9]+.*")) {  // Check if the word contains any alphanumeric characters
                validWordCount++;
            }
        }
        return validWordCount;
    }
          
          
          
          
    
}
