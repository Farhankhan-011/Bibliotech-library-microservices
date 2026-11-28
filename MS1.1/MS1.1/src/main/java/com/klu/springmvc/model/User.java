	package com.klu.springmvc.model;
	
	import jakarta.persistence.Column;
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.Table;
	
	@Entity
	@Table(name = "User_tab")
	public class User {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(unique = true)
	    private Integer id;
	
	    @Column(unique = true, nullable = false)
	    private String username;
	
	    private String password;
	
	    private Integer role;
	
	    // Default constructor required by JPA/Jackson
	    public User() {
	    }
	
	    // Parameterized constructor
	    public User(Integer id, String username, String password, Integer role) {
	        super();
	        this.id = id;
	        this.username = username;
	        this.password = password;
	        this.role = role;
	    }
	
	    // Getters and Setters
	
	    public Integer getId() {
	        return id;
	    }
	
	    public void setId(Integer id) {
	        this.id = id;
	    }
	
	    public String getUsername() {
	        return username;
	    }
	
	    public void setUsername(String username) {
	        this.username = username;
	    }
	
	    public String getPassword() {
	        return password;
	    }
	
	    public void setPassword(String password) {
	        this.password = password;
	    }
	
	    public Integer getRole() {
	        return role;
	    }
	
	    public void setRole(Integer role) {
	        this.role = role;
	    }
	
	    @Override
	    public String toString() {
	        return "User [id=" + id
	                + ", username=" + username
	                + ", password=" + password
	                + ", role=" + role + "]";
	    }
	}