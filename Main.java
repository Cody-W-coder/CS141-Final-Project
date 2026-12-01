package cs141finalproject;

public class Main{
	public static void main(String[] args) {
		World world = new World();
		
		world.createPeople(20);
		
		world.createPlaces(5);
		
		System.out.println("Social Life Simulator by Cody Williams");
		System.out.println();
		
		System.out.println("P = Person | * = Popular Place | . = Empty");
		
		System.out.println("------------------------");
		
		for (int turn = 1; turn <= 5; turn++) {

		    System.out.println("\nTurn " + turn);

		    System.out.println();
		    
		    world.movePeople();
		    
		    world.updateHappiness();
		    
		    world.updatePopularity();
		    
		    System.out.println("Average Happiness: " + world.calculateAverageHappiness() + "%");
		    
		    world.displayGrid();
		    
		    System.out.println("\nPopular Place Stats:");

		    for (int i = 0; i < world.places.size(); i++) {
		        PopularPlace place = world.places.get(i);
		        System.out.println("Place " + (i + 1) + ": Popularity = " + place.popularity);
		    }

		}
		
		System.out.println("------------------------");
		
		System.out.println("Population: " + world.people.size());
		
		for (int i = 0; i < world.people.size(); i++) {

		    Person person = world.people.get(i);

		    System.out.println("Person " + (i + 1)
		            + ": X = " + person.x
		            + ", Y = " + person.y);

		}
		
		System.out.println("Grid Rows:" + world.grid.length);
		System.out.println("Grid Columns:" + world.grid[0].length);
		
		
		System.out.println("Social Life Simulator");
		System.out.println("New world successfully created!");
		
		System.out.println("\nPopular Places:");

		for (int i = 0; i < world.places.size(); i++) {

		    PopularPlace place = world.places.get(i);

		    System.out.println("Place " + (i + 1) + ": X = " + place.x + ", Y = " + place.y
		            + ", Popularity = " + place.popularity);
		}
	}
	
}
