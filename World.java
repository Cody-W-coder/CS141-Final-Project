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

public void movePeople() {

    Random random = new Random();

    for (int i = 0; i < people.size(); i++) {

        Person person = people.get(i);

        int direction = chooseDirection(person);

        if (direction == -1) {
            continue;
        }

        boolean moved = attemptMove(person, direction);

        if (!moved) {
            int randomDirection = random.nextInt(4);
            attemptMove(person, randomDirection);
        }
    }
}

public boolean attemptMove(Person person, int direction) {
	
	int newX = person.x;
	int newY = person.y;
	
	if (direction == 0) {
	    newY--;
	} else if (direction == 1) {
	    newY++;
	} else if (direction == 2) {
	    newX--;
	} else if (direction == 3) {
	    newX++;
	}
	
	if (newX >= 0 && newX < width && newY >= 0 && newY < height
            && grid[newY][newX] == 0) {

        grid[person.y][person.x] = 0;

        person.x = newX;
        person.y = newY;

        grid[newY][newX] = 1;

        return true;
    }

    return false;
	
}

public void updateHappiness() {
	for (int i = 0; i < people.size(); i++) {

	    Person person = people.get(i);
	    
	    PopularPlace nearestPlace = findNearestPlace(person);
	    int distance = calculateDistance(person, nearestPlace);
	    
	    if (distance <= 2) {
	        person.happiness += 5;
	    } else {
	        person.happiness -= 2;
	    }
	    
	    if (person.happiness > 100) {
	        person.happiness = 100;
	    }

	    if (person.happiness < 0) {
	        person.happiness = 0;
	    }

	}
}

public void updatePopularity() {
	
	Random random = new Random();
	
	for (int i = 0; i < places.size(); i++) {
	    PopularPlace place = places.get(i);
	    int change = random.nextInt(5) - 2;
	    place.popularity += change;
	    
	    if (place.popularity > 100) {
	        place.popularity = 100;
	    }

	    if (place.popularity < 0) {
	        place.popularity = 0;
	    }
	}
}

public int calculateAverageHappiness() {
	
	int totalHappiness = 0;
	
	for (int i = 0; i < people.size(); i++) {
	    Person person = people.get(i);
	    totalHappiness += person.happiness;
	}
	
	return totalHappiness / people.size();
}

public void displayGrid() {

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {
        	

            if (grid[y][x] == 0) {
                System.out.print(". ");

            } else if (grid[y][x] == 1) {
                System.out.print("P ");

            } else if (grid[y][x] == 2) {
                System.out.print("* ");
            }

        }
        
        System.out.println();
        
    }
}

public int calculateDistance(Person person, PopularPlace place) {
	
	int horizontalDistance = Math.abs(person.x - place.x);
	int verticalDistance = Math.abs(person.y - place.y);
	
	return horizontalDistance + verticalDistance;
}

public PopularPlace findNearestPlace(Person person) {
	PopularPlace nearestPlace = places.get(0);
	int nearestDistance = calculateDistance(person, nearestPlace);
	for (int i = 1; i < places.size(); i++) {
		PopularPlace currentPlace = places.get(i);
		int currentDistance = calculateDistance(person, currentPlace);
		if (currentDistance < nearestDistance) {
			nearestPlace = currentPlace;
			nearestDistance = currentDistance;
		}
	}
	return nearestPlace;
}

public int chooseDirection(Person person) {
	
	PopularPlace target = findNearestPlace(person);
	
	if (target.x > person.x) {
	    return 3;
	}
	if (target.x < person.x) {
	    return 2;
	}
	
	if (target.y > person.y) {
	    return 1;
	}

	if (target.y < person.y) {
	    return 0;
	}
	
	return -1;
}


}
