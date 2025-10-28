import java.io.*;
import java.util.*;

public class TestSNS {
    private static final String FILE_NAME = "tweet.txt";
    private static List<String> posts = new ArrayList<>();

    public static void main(String[] args) {
        // 起動時にファイルから読み込み
        loading();

        Scanner sc = new Scanner(System.in);
        System.out.println("=== 簡易SNSアプリ ===");

        String inputnum;
        String content;

        while (true) {
            System.out.println("\n1: 投稿  2: TLを表示  9: 終了");
            System.out.print("選択: ");
            inputnum = sc.nextLine();
            int num = 0;

            //入力された値のチェック
            try {
                num = Integer.parseInt(inputnum);
                //System.out.println(num);
            } catch (NumberFormatException e) {
                System.out.println("数値を入力してください。");
                continue;
            }
            

            if (num == 1) {
                System.out.print("投稿内容を入力: ");
                content = sc.nextLine();
                addPost(content);
            } else if (num == 2) {
                showTimeline();
            } else if (num == 9) {
                System.out.println("終了");
                break;
            } else {
                System.out.println("無効な入力です。");
            }
        }

        sc.close();
    }

    // 投稿を追加してファイルに書き込む
    private static void addPost(String content) {
        posts.add(content);
        try (BufferedWriter bw = new BufferedWriter(
        new OutputStreamWriter(new FileOutputStream(FILE_NAME, true), "UTF-8"))) {
            bw.write(content);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("書き込みエラー" + e.getMessage());
        }
        System.out.println("投稿完了");
    }

    // TL表示
    private static void showTimeline() {
        System.out.println("\n=== タイムライン ===");
        if (posts.isEmpty()) {
            System.out.println("0件 投稿なし");
        } else {
            for (int i = 0; i < posts.size(); i++) {
                System.out.println((i + 1) + ": " + posts.get(i));
            }
        }
    }

    // 起動時にファイルから投稿を読み込む
    private static void loading() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(FILE_NAME), "UTF-8")))  {
            String line;
            while ((line = br.readLine()) != null) {
                posts.add(line);
            }
            System.out.println( posts.size() + "件の投稿を表示中");
        } catch (IOException e) {
            System.out.println("読み込めない " + e.getMessage());
        }
    }
}