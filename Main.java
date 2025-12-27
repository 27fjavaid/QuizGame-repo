import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        String [] questions = {"Who wrote the Harry Potter Series?", 
        "Which planet is known as the Red Planet?",
         "What is the largest ocean on Earth?", 
         "Which company created the video game \"Fortnite\"?", 
         "Who is the singer of the song \"Shape of You\"?", 
         "What year did the first iPhone release?",
          "Which artist painted the Mona Lisa?", 
          "Which TV show features a coffee shop called Central Perk?", 
          "Who plays Iron Man in the Marvel Cinematic Universe?", 
          "Which social media uses a ghost as its logo?"};

          String [][] options = {{"1. J.R.R. Tolkien", "2. J.K. Rowling", "3. Suzanne Collins", "4. Rick Riordan"},
           {"1. Venus", "2. Mars", "3. Jupiter", "4. Mercury"}, 
           {"1. Atlantic", "2. Indian", "3. Pacific", "4. Arctic"}, 
           {"1. Blizzard", "2. Epic Games", "3. Vavle", "4. Riot Games"}, 
           {"1. Justin Bieber", "2. Ed Sheeran", "3. Shawn Mendes", "4. Bruno Mars"}, 
           {"1. 2005", "2. 2007", "3. 2009", "4. 2010"},
            {"1. Vincent Van Gough", "2. Pablo Picasso", "3. Leonardo da Vinci", "4. Claude Monet"},
             {"1. How I met Your Mother", "2. Friends", "3. The Big Bang Theory", "4. Gilmore Girls"}, 
             {"1. Chris Evans", "2. Robert Downey Jr.", "3. Chris Hemsworth", "4. Mark Ruffalo"}, 
             {"1. Instagram", "2. Snapchat", "3. TikTok", "4. Twitter"}};

            int[] answers = {2, 2, 3, 2, 2, 2, 2, 2, 2, 2};
            int score = 0; 
            int guess; 
            Scanner scanner = new Scanner(System.in); 

            System.out.println("Welcome to the Quiz Game!");

            for(int i = 0; i < questions.length; i++){
                System.out.println(questions[i]);

                for(String option: options[i]){
                    System.out.println(option);
                }
                System.out.print("Enter your guess: ");
                guess = scanner.nextInt();

                if(guess == answers[i]){
                    System.out.println("CORRECT!");
                    score++;
                }
                else{
                    System.out.println("WRONG!");
                }
            }
            System.out.println("Your final score is: " + score + " out of " + questions.length);

            scanner.close();
    }
}
