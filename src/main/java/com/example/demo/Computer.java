package com.example.demo;

import java.util.Random;

public class Computer {
	private static final Random RANDOM = new Random();
	
	public Hand generateHand() {
		Hand[] hands = Hand.values();
		int randomIndex = RANDOM.nextInt(hands.length);
		return hands[randomIndex];
	}
}
