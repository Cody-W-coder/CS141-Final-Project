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

    // Constructor
    public World() {
        width = 20;
        height = 20;
        
        grid = new int[height][width];
        
        people = new ArrayList<Person>();
    }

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

    

}
