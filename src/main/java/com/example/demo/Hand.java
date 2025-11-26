package com.example.demo;

public enum Hand {
	ROCK("グー"), SCISSORS("チョキ"), PAPER("パー");
	
	private final String name;
	
	Hand(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
}
