package game;
//singleton class
public class Validator{

    private static Validator instance = null;


    private Validator(){};

    public static synchronized Validator getInstance(){
        if (instance == null) instance = new Validator();
        return instance;
    }


    public boolean validateInputString(String userInput){
        //String pieceChars = "KQRBNP";
        String boardLetters = "abcdefgh";
        String boardNumbers = "12345678";
        //Format: b1-c3
        if (userInput.length() == 5 
        && boardLetters.indexOf(userInput.charAt(0)) != -1
        && boardNumbers.indexOf(userInput.charAt(1)) != -1
        && userInput.charAt(2) == '-'
        && boardLetters.indexOf(userInput.charAt(3)) != -1
        && boardNumbers.indexOf(userInput.charAt(4)) != -1){
            return true;
        }
        return false;
    }
}