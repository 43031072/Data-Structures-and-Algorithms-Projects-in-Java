//MAFORA KM
//43031072

import java.io.*;
import java.util.*;

public class MyHangman
{
    public static int MAX_GUESSES = 7;
    public static MyArrayListHM<String> words = new MyArrayListHM<String>();
    public static MyArrayListHM<Character> secretWord = new MyArrayListHM<Character>();
    public static MyArrayListHM<Character> guessedWord = new MyArrayListHM<Character>();
    public static int guessesLeft;

    public static void main(String[] args) {

        loadWords("words.txt");
        startNewGame();
        playGame();
    }

    //Load word method to read words from words.txt file and store them in a words arrayList
    public static void loadWords(String filename)
    {
        File file = new File(filename);
        int index = 0;
        try(Scanner scan = new Scanner(file);) {
            while (scan.hasNext()) {
                String names = scan.next();
                words.add(index,names);
            }
        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }
        System.out.print("The words: ");
        System.out.println(words.toString());

        words.sortList();
        System.out.println();
        System.out.print("The sorted words: ");

        System.out.println(words.toString());
    }

    //This method initialise the new game of Hangman, it also use random function to generate a secret word.
    public static void startNewGame(){
        System.out.println("\nWelcome to Hangman!\n");

        Random rand = new Random();

        int index = rand.nextInt(words.getSize());

        String name = words.get(index).toLowerCase();
//        System.out.println(name);

        char[] Name = name.toCharArray();

        Character[] characterArray = new Character[Name.length];
        for(int j = 0; j < Name.length; j++)
            characterArray[j] = Name[j];

        for(int i = 0; i < characterArray.length; i++){
            secretWord.add(i, characterArray[i]);
            //System.out.println(secretWord.get(i));

            guessedWord.add(i, '_');

            guessesLeft = MAX_GUESSES;
        }
    }

    //PlayGame() method that handles user input, updates the game state, and
    //provides feedback to the player
    public static void playGame(){

        while(guessesLeft != 0){

            System.out.println("Guessed word: " + guessedWord.toString());
            System.out.println("Guess left: " + guessesLeft);
            Scanner sc = new Scanner(System.in);

            char answer;
            System.out.print("Enter a letter: ");
            answer = sc.next().charAt(0);

            Character answers = new Character(answer);
            updateGuessedWord(answers);
            Character cha = '_';
            boolean iswordGuessed =  guessedWord.isWordGuessed(cha);
            if(iswordGuessed == true){
                System.out.println();
            }
            else{
                System.out.println("Congratulations, you  guessed the word: " + secretWord.toString().toUpperCase());
                guessesLeft = 0;
            }

        }

    }

    // This method receives the correct guessed letter as parameter and
    // updates the guessed word with the correct guessed letter.
    public static void updateGuessedWord(Character ans){
        if(guessesLeft >= 0){
            if(secretWord.contains(ans)){
                System.out.println("Correct guess");
                for(int i = 0; i < secretWord.getSize(); i++){
                    if(ans.equals(secretWord.get(i))){
                        Character Ans = Character.toUpperCase(ans);
                        guessedWord.remove(i);
                        guessedWord.add(i, Ans);
                    }
                }
            }

            else {
                System.out.println("Incorrect guess");
                guessesLeft--;
            }
        }
        else{
            System.out.println("You have ran out of guesses, and the word is not completed.\n please try again, remember that you have only 7 guesses");
        }
    }



}
//MAFORA KM
//43031072