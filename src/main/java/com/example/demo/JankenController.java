package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // モデルにデータを追加するために必要
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping; // フォームからのデータを受け取るために必要
import org.springframework.web.bind.annotation.RequestParam; // リクエストパラメータを取得するために必要

@Controller
public class JankenController {

    private final Computer computer = new Computer(); // コンピュータの手生成ロジック
    private final JankenGame game = new JankenGame(); // 勝敗判定ロジック

    /**
     * トップページ（じゃんけんの選択画面）を表示します。
     * HTTP GETリクエスト "/janken" に対応。
     */
    @GetMapping("/janken")
    public String showJankenForm(Model model) {
        // 初期表示時には特にデータは不要だが、例として初期メッセージを設定
        model.addAttribute("message", "出す手を選択してください！");
        return "index"; // src/main/resources/templates/index.html をレンダリングする
    }

    /**
     * ユーザーが手を選択して送信したときの処理。
     * HTTP POSTリクエスト "/janken" に対応。
     * @param playerChoice ユーザーが選択した手の番号 (1:グー, 2:チョキ, 3:パー)
     * @param model Thymeleafに渡すためのデータ格納オブジェクト
     * @return 結果を表示する index.html を再度レンダリングする
     */
    @PostMapping("/janken")
    public String playJanken(@RequestParam("playerChoice") int playerChoice, Model model) {
        Hand playerHand;
        try {
            switch (playerChoice) {
                case 1:
                    playerHand = Hand.ROCK;
                    break;
                case 2:
                    playerHand = Hand.SCISSORS;
                    break;
                case 3:
                    playerHand = Hand.PAPER;
                    break;
                default:
                    model.addAttribute("message", "無効な入力です。1〜3の数字を選択してください。");
                    return "index";
            }
        } catch (Exception e) {
            model.addAttribute("message", "入力エラーが発生しました。");
            return "index";
        }

        Hand computerHand = computer.generateHand(); // コンピュータの手
        String result = game.judge(playerHand, computerHand); // 勝敗判定

        // 結果をModelに格納し、Thymeleafテンプレートで表示できるようにする
        model.addAttribute("playerHand", playerHand.getName());
        model.addAttribute("computerHand", computerHand.getName());
        model.addAttribute("result", result);
        model.addAttribute("message", "もう一度挑戦しますか？"); // 次回ゲームのためのメッセージ

        return "index"; // 同じく index.html をレンダリングする
    }
}