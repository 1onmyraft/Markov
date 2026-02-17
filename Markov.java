import java.util.*;


public class Markov(){
    private static BEGINS_SENTENCE = "__$";
    private static PUNCTUATION_MARKS = ".!?$";
    private HashMap<String, ArrayList<String>> words;
    private String prevWord;

    public Markov(){
        words = new HashMap<>();
        words.put(BEGINS_SENTENCE, new ArrayList<>());
        prevWord = BEGINS_SENTENCE;
    }

    public String getSentence(){
        return "";
    }

    public void addFromFile(String s){

    }
    void addWord(String s){

    }

    String randomWord(String s){
        return "";
    }
    public String toString(){
        return "";
    }
     HashMap<String, ArrayList<String>> getWords(){
        return words;
    }

    void addLine(String s){

    }

    public boolean endsWithPunctuation(String s){
        return false;
    }

}