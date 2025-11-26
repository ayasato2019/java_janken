package com.example.demo;

public class JankenGame {
	/**
     * じゃんけんの勝敗を判定する
     */
	public String judge(Hand playerHand, Hand computerHand) {
		if (playerHand == computerHand) {
			return "引き分け";
		} else if ((playerHand == Hand.ROCK && computerHand == Hand.SCISSORS) ||
				   (playerHand == Hand.SCISSORS && computerHand == Hand.PAPER) ||
				   (playerHand == Hand.PAPER && computerHand == Hand.ROCK)) {
			return "勝ち";
		} else {
			return "負け";
		}
	}
}
