package com.example.test_target;

public class Main {

	int getTestField() {
		return 1;
	}

	void main() {
		IO.println("Hello, world!");
		IO.println("Goodbye, world!");
		int value = getTestField();
		IO.println("Got result: " + value);
	}
}