package com.primefaces.bean;

public enum Hobby {
	READING("Reading",1),SPORT("Sport",2),MUSIC("Music",3),TRAVELLING("Travelling",4),NULL("Null",5);
	
	private final String key;
    private final Integer value;

    Hobby(String key, Integer value) {
        this.key = key;
        this.value = value;
    }

	public String getKey() {
		return key;
	}

	public Integer getValue() {
		return value;
	}
}
