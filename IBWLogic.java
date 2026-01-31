import java.awt.Color;
import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;
import java.awt.event.KeyEvent;
import java.io.*;

public class IBWLogic{
   
      
   //Name of file containing all the possible "secret words"
   private static final String SECRET_WORDS_FNAME = "secret_words.txt";   
   
   //Name of file containing all the valid guess words
   private static final String VALID_GUESSES_FNAME = "valid_words.txt";   
   
   //Use for generating random numbers!
   private static final Random rand = new Random();
   
   //Dimensions of the game grid in the game window
   public static final int MAX_ROWS = 5;
   public static final int MAX_COLS = 6;
   
   //Character codes for the enter and backspace key press
   public static final char ENTER_KEY = KeyEvent.VK_ENTER; //(numeric value is: 10)
   public static final char BACKSPACE_KEY = KeyEvent.VK_BACK_SPACE; //(numeric value is: 8)
   
   //The null character value (used to represent an "empty" value for a spot on the game grid)
   public static final char NULL_CHAR = 0;
   
   //Various Color Values
   private static final Color COLOR_GREEN = new Color(53, 209, 42); //(Green... right letter right place)
   private static final Color COLOR_YELLOW = new Color(235, 216, 52); //(Yellow... right letter wrong place)
   private static final Color COLOR_DGRAY = Color.DARK_GRAY; //(Dark Gray)
   private static final Color COLOR_LGRAY = new Color(160, 163, 168); //(Light Gray)
   
   //ints representing different potential arrow directions (drawn at the end of a letter row)
   public static final int ARROW_LEFT = -1;
   public static final int ARROW_RIGHT = 1;
   public static final int ARROW_BLANK = 0;
   
   //A preset, hard-coded secret word to be use when the resepective debug is enabled
   private static final char[] DEBUG_SECRET = {'R', 'A', 'I', 'D', 'E', 'R'};      
   
   
   //...Feel free to add more **PRIMITIVE FINAL** variables of your own!

   private static final int MAX_ATTEMPTS = 5;
   private static final int MAX_SECRET_WORDS = 843;
   private static final int VALID_WORDS = 15055;

   private static String[] secretWords = new String[MAX_SECRET_WORDS];
   private static String[] validGuesses = new String [VALID_WORDS];
            
   
   
   
   
   //******************   NON-FINAL GLOBAL VARIABLES   ******************
   //********  YOU CANNOT ADD ANY ADDITIONAL NON-FINAL GLOBALS!  ******** 
   
   
   //Array storing all valid guesses read out of the respective file
   private static String[] dictionary;
   
   //The active row/col where the user left off typing
   private static int activeRow, activeCol;
      
   //The indices out of the dictionary where the current "leftmost" and 
   //"rightmost" (ie alphabetically earliest and latest, respetively) occur
   private static int leftmostWordIdx, rightmostWordIdx;
   
   //*******************************************************************
   
   
   
   
   //Short for "initilaize".  This function gets called ONCE when the game is  
   //very first launched before the user has the opportunity to do anything.
   //
   //Should perform any initialization that needs to happen at the start of the game,
   //and return the randomly chosen "secret word" as a char array
   //
   //If either of the valid guess or secret words files cannot be read, or are
   //missing the word count in the first line) this function returns null.


   private static char[] secretWord;

   public static char[] init(){

      //return getSecretWordArr();//placeholder... fix me for Part 3.1.1 step 1!
      //return new char[] {'R', 'A', 'I', 'D', 'E', 'R'};

      secretWords = readDictionary(SECRET_WORDS_FNAME);
        if (secretWords == null) {
            System.exit(1);
        }


      validGuesses = readValidWords(VALID_GUESSES_FNAME);
        if (validGuesses == null) {
          System.exit(1);
        }




        if (GameLauncher.DEBUG_USE_PRESET_SECRET) {
            secretWord = DEBUG_SECRET;
        }
        else {
        secretWord = selectRandomSecretWord();
        }

        leftmostWordIdx = 0;
        rightmostWordIdx = secretWords.length - 1;

        // already implemented remove before submission
        //if (GameLauncher.DEBUG_SHOW_SECRET) {
          //  displaySecretWord();
        //}


        return secretWord;
    }

    // already implemented remove before submission
    /*
      private static void displaySecretWord() {
        for (int i = 0; i < secretWord.length; i++) {

          IBWGraphics.setCellChar(0, i, secretWord[i]);
          IBWGraphics.setCellColor(0, i, COLOR_GREEN);
        }
      }
    */








    public static String[] readDictionary(String filename) {
    try (Scanner scanner = new Scanner(new File(filename))) {
        int wordCount = Integer.parseInt(scanner.nextLine().trim());
        String[] words = new String[wordCount];
        for (int i = 0; i < wordCount; i++) {
            if (scanner.hasNextLine()) {
                words[i] = scanner.nextLine().toUpperCase();
            }
        }
        return words;
    } catch (Exception e) {
        System.exit(1);
    }
    return null;
}

    public static String[] readValidWords(String filename) {
      try (Scanner scanner = new Scanner(new File(filename))) {
        int wordCount = Integer.parseInt(scanner.nextLine().trim());
        String[] words = new String[wordCount];

        for (int i = 0; i < wordCount; i++) {
            if (scanner.hasNextLine()) {
                words[i] = scanner.nextLine().toUpperCase();
            }
        }
        return words;
      }
      catch (Exception e) {
        System.exit(1);

      }

      return null;
    }


      private static char[] selectRandomSecretWord() {
        int randomIndex = rand.nextInt(secretWords.length);
        return secretWords[randomIndex].toCharArray();
    }




   //Complete your warmup task (Section 3.1.1 step 2) here by calling the requisite
   //functions out of IBWGraphics.
   //This function gets called ONCE after the graphics window has been
   //initialized and init has been called.
   public static void warmup(){

     //All of your warmup code will go in here except for the
     //"wiggle" task (3.1.1 step 3)... where will that go?
/*
     // first row
     IBWGraphics.setCellChar(0, 0, 'C');
     IBWGraphics.setCellColor(0, 0, Color.YELLOW);

     //IBWGraphics.setCellColor(0, 0, Color.WHITE);
    // Testing what would happen if I combined 2 colors together

     // second row
     IBWGraphics.setCellChar(1, 3, 'O');
     IBWGraphics.setArrowDirection(1, -1); // left direction

     //third row
     IBWGraphics.setArrowDirection(2, 1); // right direction

     //4th row
     IBWGraphics.setCellChar(3, 5, 'S');
     IBWGraphics.setCellColor(3, 5, Color.GREEN);

     //5th row
     IBWGraphics.setCellChar(4, 5, 'C');
     IBWGraphics.setCellColor(4, 5, Color.GRAY);

     //Keyboard key color
     IBWGraphics.setKeyboardColor('C', Color.GREEN);
     IBWGraphics.setKeyboardColor('U', Color.GRAY);
*/
   }


   //This function gets called everytime the user types a valid key on the
   //keyboard (alphabetic character, enter, or backspace) or clicks one of the
   //keys on the graphical keyboard interface.
   //
   //The key pressed is passed in as a char value.
   public static void keyReact(char key){

      //placeholder debug print message
      System.out.println("key pressed: '" + key + "' (int value: " + (int)key + ")");



      if (Character.isLetter(key)){

          if (activeCol < MAX_COLS) {
              IBWGraphics.setCellChar(activeRow, activeCol, key);
              activeCol++;
          }
      }

      else if (key == BACKSPACE_KEY) {

          if (activeCol > 0) {
              activeCol--;
              IBWGraphics.setCellChar(activeRow, activeCol, NULL_CHAR);
          }

      }


      else if (key == ENTER_KEY) {

          if (activeCol == MAX_COLS) {
            //String secretWord = new String (selectRandomSecretWord());
            String guess = getGuessFromCurrentRow();
              if (isValidGuess(guess)){
                evaluateGuess(guess);
                if (guess.equals(new String(secretWord))){
                    IBWGraphics.endGame(true);
                }
                  else{
                    updateArrowAndRange(guess);
                    activeRow++;
                    if (activeRow >= MAX_ATTEMPTS) {
                      IBWGraphics.endGame(false);
                    }

                    else{
                      activeCol = 0;

                    }
                  }
              }


      else{

        IBWGraphics.triggerWiggle(activeRow);
        }
      }
    }
 }

    private static String getGuessFromCurrentRow() {
    String guess = "";
    for (int col = 0; col < MAX_COLS; col++) {
        guess += IBWGraphics.getCellChar(activeRow, col);
    }
    return guess;
    }



    private static boolean isValidGuess(String guess) {

      if (guess.equals(new String(secretWord))) {
          return true;
      }
      if (!isValidWord(guess)) {
          return false;
      }



      int index = findIndex(secretWords, guess);
      if (index != -1 ){
          return isInRange(guess);
      }
      return findIndex(validGuesses, guess) != -1;
      //return true;
      }




    private static void evaluateGuess(String guess) {
    //char[] secretArray = secretWord.toCharArray();
    char[] guessArray = guess.toCharArray();
    boolean[] usedInSecret = new boolean[MAX_COLS];
    boolean[] coloredInGuess = new boolean[MAX_COLS];

    // First : Mark green (correct position)
    for (int i = 0; i < MAX_COLS; i++) {
        if (guessArray[i] == secretWord[i]) {
            IBWGraphics.setCellColor(activeRow, i, COLOR_GREEN);
            IBWGraphics.setKeyboardColor(guessArray[i], COLOR_GREEN);
            usedInSecret[i] = true;
            coloredInGuess[i] = true;

        }
    }

    // Second : Mark yellow or gray
    for (int i = 0; i < MAX_COLS; i++) {
        if (!coloredInGuess[i]) {
            boolean found = false;
            for (int j = 0; j < MAX_COLS; j++) {
                if (!usedInSecret[j] && guessArray[i] == secretWord[j]) {
                    IBWGraphics.setCellColor(activeRow, i, COLOR_YELLOW);
                    if (IBWGraphics.getKeyboardColor(guessArray[i]) != COLOR_GREEN) {
                        IBWGraphics.setKeyboardColor(guessArray[i], COLOR_YELLOW);
                    }

                    usedInSecret[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found) {
                IBWGraphics.setCellColor(activeRow, i, COLOR_DGRAY);
                if (IBWGraphics.getKeyboardColor(guessArray[i]) == COLOR_LGRAY) {
                    IBWGraphics.setKeyboardColor(guessArray[i], COLOR_DGRAY);
                }
            }
            coloredInGuess[i] = true;
        }
    }
}









    /*
    // a helper function to evalute guess (old version)
    private static void evaluateGuess(String guess){
        for (int col = 0; col < MAX_COLS; col++) {
            char guessedChar = guess.charAt(col);

            if (guessedChar == secretWord[col]) {
              IBWGraphics.setCellColor(activeRow, col, COLOR_GREEN);
              IBWGraphics.setKeyboardColor(guessedChar, COLOR_GREEN);
            }

            else if (isCharInWord(guessedChar, secretWord)) {
              IBWGraphics.setCellColor(activeRow, col, COLOR_YELLOW);
              if (IBWGraphics.getKeyboardColor(guessedChar) != COLOR_GREEN) {
                IBWGraphics.setKeyboardColor(guessedChar, COLOR_YELLOW);
              }
            }

            else{
                IBWGraphics.setCellColor(activeRow, col, COLOR_DGRAY);
                if (IBWGraphics.getKeyboardColor(guessedChar) == COLOR_LGRAY) {
                IBWGraphics.setKeyboardColor(guessedChar, COLOR_DGRAY);
                }
            }
          }
      }


      */



      private static boolean isCharInWord(char c, char[] word) {
        for (int i = 0; i < word.length; i++) {
            if (word[i] == c) {
                return true;
            }
        }
        return false;
      }




      private static void updateArrowAndRange(String guess) {
          if (compareWords(guess, new String(secretWord)) < 0) {
              IBWGraphics.setArrowDirection(activeRow, ARROW_RIGHT);
              leftmostWordIdx = Math.max(leftmostWordIdx, findIndex(secretWords, guess) + 1 );
          }
          else if (compareWords(guess, new String(secretWord)) > 0){
              IBWGraphics.setArrowDirection(activeRow, ARROW_LEFT);
              rightmostWordIdx = Math.min(rightmostWordIdx, findIndex(secretWords, guess) - 1);
          }
          else{
              IBWGraphics.setArrowDirection(activeRow, ARROW_BLANK);
          }



          for (int row = 0; row < activeRow; row++) {
            String previousGuess = getGuessFromRow(row);
            int arrowDirection = IBWGraphics.getArrowDirection(row);
            int comparison = compareWords(guess, previousGuess);

            if (arrowDirection == ARROW_LEFT && comparison >= 0) {
                leftmostWordIdx = Math.max(leftmostWordIdx, findIndex(secretWords, previousGuess) + 1);
            }
            else if (arrowDirection == ARROW_RIGHT && comparison <= 0) {
                rightmostWordIdx = Math.min(rightmostWordIdx, findIndex(secretWords, previousGuess) - 1);
            }
        }

      }


      private static String getGuessFromRow(int row) {
        String guess = "";
        for (int col = 0; col < MAX_COLS; col++) {
            guess += IBWGraphics.getCellChar(row, col);
        }
        return guess;
      }




      private static int compareWords(String word1, String word2) {
        int minLength = Math.min(word1.length(), word2.length());
        for (int i = 0; i < minLength; i++) {
            if (word1.charAt(i) < word2.charAt(i)) {
                return -1;
            }
            else if (word1.charAt(i) > word2.charAt(i)) {
                return 1;
            }
        }
        return 0;
      }



      private static boolean isValidWord(String word) {
        for (int i = 0; i < validGuesses.length; i++) {
            if (validGuesses[i].equals(word)) {
                return true;
            }
        }
        //
        //
        //
        //
        //
        for (int i = 0; i < secretWords.length; i++) {
            if (secretWords[i].equals(word)) {
                return true;
            }
        }
        return false;
      }
      //
      //
      //
      //
      //




      private static boolean isInRange(String word) {
        int index = findIndex(secretWords, word);

        if (index < leftmostWordIdx) {
          return false;
        }
        if (index > rightmostWordIdx) {
          return false;
        }

        return true;
      }






      private static int findIndex(String[] array, String word) {
            for (int i = 0; i < array.length; i++) {
                if (array[i].equals(word)) {
                    return i;
                }
            }
            return -1;
        }
  }


