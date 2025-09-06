# 簡易電卓コンソール対話

インポートついて

```java
import java.util.Scanner;
```

ユーザー入力処理を行うScannerクラスを使用する

```java
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 入力処理を行う int number = scanner.nextInt();
        // String text = scanner.next();などある
        scanner.close();
    }
}
```

## 用意する定義やクラスについて

・Scannerクラス：　コンソール入力をユーザーから取得するため

・変数： 数値、演算子、インスタンス生成などに使用するメモリ領域(staticなし)

・条件分岐: スイッチ、IF、使用する  演算子に応じて計算方法違いがあるため
