package assignmentForCSCC20;

public class person 
{
	private String name;
	
	public person()
	{
		name = "No name";
	}
	
	public person(String initialName)
	{
		name = initialName;
	}
	
	public void setName(String newName)
	{
		name = newName;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void writeOutput()
	{
		System.out.println("Name: " + name);
	}
	
	public boolean sameName (person otherPerson)
	{
		return(this.name.equalsIgnoreCase(otherPerson.name));
	}
	
	public class titledPerson extends person
	{
		private String title;
		
		public titledPerson()
		{
			super();
			
			title = "No title";
		}
		
		public titledPerson(String title, String name)
		{
			super(name);	
			
			title = title;
		}	
		
		public void writeOutput()
		{
			System.out.println(title + " " + this.getName());
		}
		
		public void resetter()
		{
			title = "No title";
			
			this.setName("No name");
		}
		
		public String getTitle()
		{
			return title;
		}
		
		public void setTitle(String newTitle)
		{
			title = newTitle;
		}
	}
	
	public static void main(String args[])
	{
		titledPerson tP1 = new titledPerson("Mr.", "John");
		
		person p1 = new titledPerson();
		
		
		
		p1.writeOutput();
	}
}
