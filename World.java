package cs141finalproject;

public class World {

    // Dimensions of the simulation grid
    int width;
    int height;
    
    //2D Simulation Grid
    public int[][] grid;

    // Constructor
    public World() {
        width = 20;
        height = 20;
        
        grid = new int[height][width];
    }
    
    

}
