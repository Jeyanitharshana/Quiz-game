import java.util.Scanner;
 
class QuizGame {
 
    // ── QUESTION DATA ──────────────────────────────────────────
    // Each question: {question, optionA, optionB, optionC, optionD, correctAnswer(1-4)}
    static String[][] questions = {
 
        // ── JAVA ──
        {"Which keyword creates an object in Java?",
         "create", "new", "object", "make", "2"},
 
        {"What is the entry point method of a Java program?",
         "start()", "run()", "main()", "init()", "3"},
 
        {"Which loop runs at least once?",
         "for loop", "while loop", "do-while loop", "foreach loop", "3"},
 
        {"What does OOP stand for?",
         "Ordered Object Processing", "Object Oriented Programming",
         "Open Object Platform", "Optimised Object Protocol", "2"},
 
        {"Which is NOT an OOP principle?",
         "Encapsulation", "Inheritance", "Compilation", "Polymorphism", "3"},
 
        // ── HTML ──
        {"What does HTML stand for?",
         "Hyper Text Markup Language", "High Tech Modern Language",
         "Hyper Transfer Markup Links", "Home Tool Markup Language", "1"},
 
        {"Which tag creates a hyperlink in HTML?",
         "<link>", "<href>", "<a>", "<url>", "3"},
 
        {"What does CSS stand for?",
         "Computer Style Sheets", "Creative Style System",
         "Cascading Style Sheets", "Coded Style Structure", "3"},
 
        // ── DATABASE ──
        {"What does SQL stand for?",
         "Structured Query Language", "Simple Query Logic",
         "Sequential Question Language", "System Query Layout", "1"},
 
        {"Which SQL command retrieves data?",
         "GET", "FETCH", "SELECT", "RETRIEVE", "3"},
 
        {"What does CRUD stand for?",
         "Create Read Update Delete", "Compile Run Update Debug",
         "Copy Retrieve Use Delete", "Create Retrieve Undo Destroy", "1"},
 
        {"What is a PRIMARY KEY?",
         "A key that sorts rows", "A unique identifier for each row",
         "A password for database", "The first column always", "2"},
 
        // ── PROGRAMMING ──
        {"What is a variable?",
         "A fixed constant value", "A container that stores data",
         "A type of loop", "A programming language", "2"},
 
        {"What does a function/method do?",
         "Stores data permanently", "A reusable block of code",
         "Connects to a database", "Styles the user interface", "2"},
 
        {"What is an array?",
         "A collection of items at one variable", "A type of database",
         "A loop structure", "A network protocol", "1"},
 
        // ── CS THEORY ──
        {"What does CPU stand for?",
         "Central Processing Unit", "Computer Power Unit",
         "Core Program Utility", "Central Program Uploader", "1"},
 
        {"What is RAM?",
         "Read Access Module", "Random Access Memory",
         "Rapid Application Manager", "Runtime Analysis Method", "2"},
 
        {"What does HTTP stand for?",
         "Hyper Text Transfer Protocol", "High Tech Transfer Process",
         "Home Terminal Transfer Port", "Hyper Transfer Text Program", "1"},
 
        {"What is recursion?",
         "A loop that counts up", "A function that calls itself",
         "A type of array", "A database query", "2"},
 
        {"What does API stand for?",
         "Automated Program Interface", "Application Programming Interface",
         "Advanced Protocol Integration", "Accessible Program Index", "2"},
    };
 
    // ── GAME VARIABLES ─────────────────────────────────────────
    static int score        = 0;
    static int correct      = 0;
    static int wrong        = 0;
    static int totalPlayed  = 0;
    static int bestScore    = -1;
    static Scanner scanner  = new Scanner(System.in);
 
    // ══════════════════════════════════════════════════════════
    //  MAIN
    // ══════════════════════════════════════════════════════════
    public static void main(String[] args) {
        showWelcome();
 
        boolean playing = true;
        while (playing) {
            // Step 1: Choose difficulty
            int totalTime = chooseDifficulty();
 
            // Step 2: Choose number of questions
            int numQuestions = chooseNumQuestions();
 
            // Step 3: Shuffle & pick questions
            String[][] selected = shuffleAndPick(numQuestions);
 
            // Step 4: Play the quiz
            playQuiz(selected, totalTime);
 
            // Step 5: Show results
            showResults(numQuestions);
 
            // Step 6: Play again?
            playing = playAgain();
        }
 
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   Thanks for playing! 👋      ║");
        System.out.println("║   Final Best: " + (bestScore >= 0 ? bestScore + "%" : "N/A") +
                           "            ║");
        System.out.println("╚══════════════════════════════╝");
        scanner.close();
    }
 
    // ══════════════════════════════════════════════════════════
    //  WELCOME SCREEN
    // ══════════════════════════════════════════════════════════
    static void showWelcome() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         🧠  QUIZ MASTER  🧠           ║");
        System.out.println("║    Java · HTML · Database · CS       ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  Test your programming knowledge!    ║");
        System.out.println("║  20 questions  ·  4 options each     ║");
        System.out.println("║  Score points  ·  Beat your best!    ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();
    }
 
    // ══════════════════════════════════════════════════════════
    //  CHOOSE DIFFICULTY
    // ══════════════════════════════════════════════════════════
    static int chooseDifficulty() {
        System.out.println("┌─── SELECT DIFFICULTY ──────────────┐");
        System.out.println("│  1. 😊 Easy   — 20 pts per correct  │");
        System.out.println("│  2. 😤 Medium — 30 pts per correct  │");
        System.out.println("│  3. 🔥 Hard   — 50 pts per correct  │");
        System.out.println("└────────────────────────────────────┘");
        System.out.print("  Enter choice (1-3): ");
 
        int choice = getValidInt(1, 3);
        String[] labels = {"Easy", "Medium", "Hard"};
        int[]    points = {20, 30, 50};
 
        System.out.println("  ✅ Difficulty: " + labels[choice - 1]
                           + " (" + points[choice - 1] + " pts/correct)\n");
        return choice;
    }
 
    // ══════════════════════════════════════════════════════════
    //  CHOOSE NUMBER OF QUESTIONS
    // ══════════════════════════════════════════════════════════
    static int chooseNumQuestions() {
        System.out.println("┌─── NUMBER OF QUESTIONS ─────────────┐");
        System.out.println("│  1. Quick  — 5 questions             │");
        System.out.println("│  2. Normal — 10 questions            │");
        System.out.println("│  3. Full   — 20 questions (all)      │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("  Enter choice (1-3): ");
 
        int choice = getValidInt(1, 3);
        int[] counts = {5, 10, 20};
        int   num    = counts[choice - 1];
        System.out.println("  ✅ " + num + " questions selected!\n");
        return num;
    }
 
    // ══════════════════════════════════════════════════════════
    //  SHUFFLE & PICK QUESTIONS
    // ══════════════════════════════════════════════════════════
    static String[][] shuffleAndPick(int n) {
        // Fisher-Yates shuffle
        String[][] pool = questions.clone();
        for (int i = pool.length - 1; i > 0; i--) {
            int j = (int)(Math.random() * (i + 1));
            String[] tmp = pool[i];
            pool[i] = pool[j];
            pool[j] = tmp;
        }
        // Pick first n
        int count = Math.min(n, pool.length);
        String[][] picked = new String[count][];
        for (int i = 0; i < count; i++) picked[i] = pool[i];
        return picked;
    }
 
    // ══════════════════════════════════════════════════════════
    //  PLAY QUIZ
    // ══════════════════════════════════════════════════════════
    static void playQuiz(String[][] qs, int difficulty) {
        score   = 0;
        correct = 0;
        wrong   = 0;
        totalPlayed++;
 
        int[] pointsTable = {20, 30, 50};
        int   pts         = pointsTable[difficulty - 1];
 
        System.out.println("══════════════════════════════════════");
        System.out.println("  🚀 QUIZ STARTED! Good luck!");
        System.out.println("══════════════════════════════════════\n");
 
        for (int i = 0; i < qs.length; i++) {
            String[] q      = qs[i];
            int      qNum   = i + 1;
            int      total  = qs.length;
            int      ansKey = Integer.parseInt(q[5]);
 
            // ── Print question ──
            System.out.println("┌─────────────────────────────────────");
            System.out.printf( "│  Q%d of %d   [Score: %d pts]%n",
                               qNum, total, score);
            System.out.println("│");
            System.out.println("│  " + q[0]);
            System.out.println("│");
            System.out.println("│  A) " + q[1]);
            System.out.println("│  B) " + q[2]);
            System.out.println("│  C) " + q[3]);
            System.out.println("│  D) " + q[4]);
            System.out.println("└─────────────────────────────────────");
            System.out.print("  Your answer (A/B/C/D): ");
 
            // ── Get answer ──
            int userAns = getLetterAnswer();
 
            // ── Check answer ──
            if (userAns == ansKey) {
                score += pts;
                correct++;
                System.out.println("  ✅ CORRECT! +" + pts + " points\n");
            } else {
                wrong++;
                String[] opts = {"A", "B", "C", "D"};
                System.out.println("  ❌ WRONG! Correct answer: "
                        + opts[ansKey - 1] + ") " + q[ansKey] + "\n");
            }
 
            // ── Progress bar ──
            printProgressBar(qNum, total);
        }
    }
 
    // ══════════════════════════════════════════════════════════
    //  SHOW RESULTS
    // ══════════════════════════════════════════════════════════
    static void showResults(int total) {
        double pct = ((double) correct / total) * 100;
        if (pct > bestScore) bestScore = (int) pct;
 
        // Result emoji
        String emoji, grade;
        if      (pct == 100){ emoji = "🏆"; grade = "PERFECT!"; }
        else if (pct >= 80) { emoji = "🎉"; grade = "EXCELLENT!"; }
        else if (pct >= 60) { emoji = "👍"; grade = "GOOD JOB!"; }
        else if (pct >= 40) { emoji = "📚"; grade = "KEEP STUDYING!"; }
        else                { emoji = "💪"; grade = "DONT GIVE UP!"; }
 
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║           📊 FINAL RESULTS           ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf( "║  %s %-33s║%n", emoji, grade);
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf( "║  ✅ Correct  : %-23d║%n", correct);
        System.out.printf( "║  ❌ Wrong    : %-23d║%n", wrong);
        System.out.printf( "║  📝 Total    : %-23d║%n", total);
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf( "║  ⭐ Score    : %-23d║%n", score);
        System.out.printf( "║  📈 Accuracy : %-22s║%n",
                           String.format("%.1f%%", pct));
        System.out.printf( "║  🏅 Best     : %-22s║%n",
                           bestScore >= 0 ? bestScore + "%" : "N/A");
        System.out.println("╚══════════════════════════════════════╝");
 
        // Star rating
        System.out.print("\n  Rating: ");
        int stars = (int)(pct / 20);
        for (int i = 0; i < 5; i++) System.out.print(i < stars ? "★" : "☆");
        System.out.println("  (" + stars + "/5)\n");
    }
 
    // ══════════════════════════════════════════════════════════
    //  PLAY AGAIN?
    // ══════════════════════════════════════════════════════════
    static boolean playAgain() {
        System.out.print("  Play again? (yes / no): ");
        String input = scanner.nextLine().trim().toLowerCase();
        System.out.println();
        return input.equals("yes") || input.equals("y");
    }
 
    // ══════════════════════════════════════════════════════════
    //  HELPER: Get valid integer in range
    // ══════════════════════════════════════════════════════════
    static int getValidInt(int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) return val;
                System.out.print("  ⚠ Enter a number between "
                                  + min + " and " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("  ⚠ Invalid input! Try again: ");
            }
        }
    }
 
    // ══════════════════════════════════════════════════════════
    //  HELPER: Get letter answer A/B/C/D → 1/2/3/4
    // ══════════════════════════════════════════════════════════
    static int getLetterAnswer() {
        while (true) {
            String input = scanner.nextLine().trim().toUpperCase();
            switch (input) {
                case "A": return 1;
                case "B": return 2;
                case "C": return 3;
                case "D": return 4;
                default:
                    System.out.print("  ⚠ Enter A, B, C, or D: ");
            }
        }
    }
 
    // ══════════════════════════════════════════════════════════
    //  HELPER: Print progress bar
    // ══════════════════════════════════════════════════════════
    static void printProgressBar(int current, int total) {
        int    barLen  = 20;
        int    filled  = (int)((double) current / total * barLen);
        double pct     = (double) current / total * 100;
 
        System.out.print("  Progress: [");
        for (int i = 0; i < barLen; i++) {
            System.out.print(i < filled ? "█" : "░");
        }
        System.out.printf("] %d/%d (%.0f%%)%n%n", current, total, pct);
    }
}
 