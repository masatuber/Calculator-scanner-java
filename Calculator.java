import java.util.Scanner;
public class Calculator {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("簡単な計算機へようこそ！");
    //ユーザーから初期値受け取る
    System.out.print("最初の数値を入力してください：");
    double num1 = scanner.nextDouble();
    //ユーザーから演算子取得
    System.out.print("演算子を入力してください（＋、-、*、/）：");
    char operator = scanner.next().charAt(0);
    //ユーザーから2番目の数値を取得
    System.out.print("2番目の数値を入力してください：");
    double num2 = scanner.nextDouble();
    //計算を実行する、初期値を代入しケースで処理変更
    double result = 0.0;
    switch (operator) {
      case '+':
        result = num1 + num2;
        break;
      case '-':
        result = num1 - num2;
        break;
      case '*':
        result = num1 * num2;
        break;
      case '/':
      //0で割れないので、条件、変数が0ではない時に演算させる
        if(num2 != 0) {
          result = num1 / num2;
        } else {
          System.out.println("エラー：0を割ることが出来ません");
          scanner.close();
          return;
        }
        break;
      default:
        System.out.println("無効な演算子です");
        scanner.close();
        return;
    }
    //結果を表示する
    System.out.println(num1 + "" + operator + "" + num2 + "=" + result);
    scanner.close();
  }
}
