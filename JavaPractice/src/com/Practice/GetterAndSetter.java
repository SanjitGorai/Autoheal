package com.Practice;

public class GetterAndSetter {
		
	 
	  private String name;
	  
	  public void setName(String name) {
	        this.name = name;
	    }

	    
	    public String getName() {
	        return name;
	    }
	  
	public static void main(String[] args) {
		GetterAndSetter obj=new GetterAndSetter();
		obj.setName("Swipewire");
		System.out.println(obj.getName());
		
	}

}
