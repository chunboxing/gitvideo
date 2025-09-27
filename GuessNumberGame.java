import java.util.Scanner;
import java.util.Random;

public class GuessNumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        // 游戏设置
        int minNumber = 1;
        int maxNumber = 200;
        int maxAttempts = 10;
        int totalGames = 0;
        int totalWins = 0;
        
        System.out.println("欢迎来到猜数字游戏！");
        System.out.println("我已经想好了一个 " + minNumber + " 到 " + maxNumber + " 之间的数字。");
        System.out.println("你有 " + maxAttempts + " 次机会来猜对这个数字。");
        System.out.println("输入 'quit' 可以随时退出游戏。\n");
        
        boolean playAgain = true;
        
        while (playAgain) {
            totalGames++;
            int targetNumber = random.nextInt(maxNumber) + minNumber;
            int attempts = 0;
            boolean hasWon = false;
            
            System.out.println("=== 第 " + totalGames + " 轮游戏开始 ===");
            
            while (attempts < maxAttempts && !hasWon) {
                System.out.print("请输入你的猜测 (还剩 " + (maxAttempts - attempts) + " 次机会): ");
                String input = scanner.nextLine().trim();
                
                // 检查是否退出
                if (input.equalsIgnoreCase("quit")) {
                    System.out.println("游戏结束。正确的数字是: " + targetNumber);
                    System.out.println("感谢游玩！");
                    scanner.close();
                    return;
                }
                
                // 验证输入是否为数字
                if (!input.matches("\\d+")) {
                    System.out.println("请输入有效的数字！\n");
                    continue;
                }
                
                int guess = Integer.parseInt(input);
                attempts++;
                
                // 检查猜测是否正确
                if (guess == targetNumber) {
                    hasWon = true;
                    totalWins++;
                    System.out.println("恭喜你！猜对了！数字就是 " + targetNumber + "。");
                    System.out.println("你用了 " + attempts + " 次尝试。\n");
                } else if (guess < targetNumber) {
                    System.out.println("太小了！请再试一次。\n");
                } else {
                    System.out.println("太大了！请再试一次。\n");
                }
            }
            
            if (!hasWon) {
                System.out.println("很遗憾，你没有猜对。正确的数字是: " + targetNumber + "\n");
            }
            
            // 询问是否再玩一次
            System.out.print("是否再玩一次？(输入 'yes' 或 'y' 继续，其他输入退出): ");
            String response = scanner.nextLine().trim();
            if (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("y")) {
                playAgain = false;
            }
            System.out.println();
        }
        
        // 显示游戏统计
        System.out.println("游戏结束！");
        System.out.println("你玩了 " + totalGames + " 轮游戏，赢了 " + totalWins + " 轮。");
        System.out.println("胜率: " + (totalWins * 100 / totalGames) + "%");
        System.out.println("感谢游玩！再见！");
        
        scanner.close();
    }
}