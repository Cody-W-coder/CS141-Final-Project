package cs141finalproject;

import java.util.ArrayList;
import java.util.Random;

public class World {

    // Dimensions of the simulation grid
    int width;
    int height;
    
    // 2D Simulation Grid
    public int[][] grid;
    
    // The Population
    public ArrayList<Person> people;
    
    // The Popular Places
    public ArrayList<PopularPlace> places;

    // Constructor
    public World() {
    	
        width = 20;
        height = 20;
        
        grid = new int[height][width];
        
        people = new ArrayList<Person>();
        
        places = new ArrayList<PopularPlace>();
    }

 // Creates People 
    
public void createPeople(int numberOfPeople) {

    Random random = new Random();

    for (int i = 0; i < numberOfPeople; i++) {

        int x = random.nextInt(width);
        int y = random.nextInt(height);

        // Find an empty cell
        while (grid[y][x] != 0) {
            x = random.nextInt(width);
            y = random.nextInt(height);
        }

        // Create a person
        Person person = new Person(x, y);

        // Add person to population
        people.add(person);

        // Mark cell as occupied
        grid[y][x] = 1;
    }

}

    // Creates Places

public void createPlaces(int numberOfPlaces) {

    Random random = new Random();

    for (int i = 0; i < numberOfPlaces; i++) {

        int x = random.nextInt(width);
        int y = random.nextInt(height);

        // Find an empty cell
        while (grid[y][x] != 0) {
            x = random.nextInt(width);
            y = random.nextInt(height);
        }

        // Create a popular place
        PopularPlace place = new PopularPlace(x, y, 50);

        // Add place to the list
        places.add(place);

        // Mark cell as occupied
        grid[y][x] = 2;
    }
}
}
