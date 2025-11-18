import java.io.*;
import java.util.*;

public class MathPuzzleGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();
        
        System.out.println("1. Easy  2. Medium  3. Hard");
        System.out.print("Choose (1-3): ");
        int level = Integer.parseInt(sc.nextLine());
        int max = level == 1 ? 10 : level == 2 ? 20 : 50;
        String diff = level == 1 ? "Easy" : level == 2 ? "Medium" : "Hard";
        
        List<String> qList = loadQuestions("questions.txt");
        int score = 0;
        Random r = new Random();
        
        System.out.println("\nHi " + name + "! Let's play (" + diff + ")\n");
        
        for (int i = 0; i < 10; i++) {
            int a, b;
            String op;
            
            if (i < qList.size()) {
                String[] p = qList.get(i).split(" ");
                a = Integer.parseInt(p[0]);
                op = p[1];
                b = Integer.parseInt(p[2]);
            } else {
                a = r.nextInt(max) + 1;
                b = r.nextInt(max) + 1;
                op = r.nextInt(3) == 0 ? "+" : r.nextInt(2) == 0 ? "-" : "*";
                if (op.equals("-") && a < b) { int t = a; a = b; b = t; }
            }
            
            int ans = calc(a, op, b);
            System.out.print((i+1) + ". " + a + " " + op + " " + b + " = ");
            int user = Integer.parseInt(sc.nextLine());
            
            if (user == ans) {
                System.out.println("Correct! +10");
                score += 10;
            } else {
                System.out.println("Wrong! Answer: " + ans);
            }
            System.out.println();
        }
        
        System.out.println("Game Over! Score: " + score + "/100");
        saveScore(name, diff, score);
    }
    
    static List<String> loadQuestions(String file) {
        List<String> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) 
                if (!line.trim().isEmpty()) list.add(line.trim());
        } catch (Exception e) {
            System.out.println("questions.txt not found → using random questions");
        }
        return list;
    }
    
    static int calc(int a, String op, int b) {
        return op.equals("+") ? a+b : op.equals("-") ? a-b : a*b;
    }
    
    static void saveScore(String name, String diff, int score) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("scores.txt", true))) {
            pw.println(name + "," + diff + "," + score + "," + new Date());
            System.out.println("Score saved!");
        } catch (Exception e) {
            System.out.println("Couldn't save score");
        }
    }
}