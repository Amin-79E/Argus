import java.util.Scanner;
import java.util.ArrayList;

public class Hangman{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        String word = "zenith";

        for(int i =0 ; i < word.length() ; i++){
            wordState.add('_');
        }

        System.out.println("_____________________________________________________________________________________________________________________________________________");
        System.out.print("\n                                                                Welcome to JAVA Hangman!\n");
        System.out.println("_____________________________________________________________________________________________________________________________________________");

        while(wrongGuesses < 6){

        System.out.print(getHangmanArt(wrongGuesses));

        System.out.print("\nThe Word: ");
            for(char c : wordState){
              System.out.print(c + " ");
            }

        System.out.print("\n\nGuess a letter: ");
        char guess = scanner.next().toLowerCase().charAt(0);

        if(word.indexOf(guess) >= 0){
            System.out.println("\nCorrect guess.\n");
            for(int i=0 ; i<word.length() ; i++){
                if(word.charAt(i) == guess){
                    wordState.set(i, guess);
                }
            }

            if(!wordState.contains('_')){
                System.out.println("\n                                                    You Won!");
                break; 
            }
        }
        else{
            System.out.print("\nWrong guess.\n");
            wrongGuesses++;
        }

      }

       if(wrongGuesses >= 6){
          System.out.print(getHangmanArt(wrongGuesses));
          System.out.println("\n                                                    You lost!");
          System.out.println("\n                                                    GAME OVER!");
        }

        System.out.println("\n                               The word was: " + word +" , means the highest point or peak.\n");
        System.out.println("_____________________________________________________________________________________________________________________________________________\n");

       scanner.close();
    }

    static String getHangmanArt(int wrongGuesses){

        return switch(wrongGuesses){

            case 0 ->  """

             
             
                       """;

            case 1 -> """
                      o
                     
                      
                      """;

            case 2 -> """
                      o
                      |

                      """;

            case 3 -> """
                      o
                     /|

                      """;

            case 4 -> """
                      o
                     /|\\

                      """;


            case 5 -> """
                      o
                     /|\\
                     /
                      """;


            case 6 -> """
                      o
                     /|\\
                     / \\
                      """;

            default -> "";

        };

    }
}
