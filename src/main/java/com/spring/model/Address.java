package com.spring.model;

import org.springframework.stereotype.Component;

@Component
public class Address {
		private String city;
		private String state;
		
		public Address() {
			System.out.println("Address default constructor");
		}
		public Address(String city, String state) {
			this.city = city;
			this.state = state;
			System.out.println("Address parameter constructor");
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
			System.out.println("set city");
		}
		public String getState() {
			return state;
		}
		public void setState(String state) {
			this.state = state;
			System.out.println("set state");
		}
		@Override
		public String toString() {
			return "Address [city=" + city + ", state=" + state + "]";
		}
		
		
}
