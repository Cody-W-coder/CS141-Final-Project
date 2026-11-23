package cs141finalproject;

public class Main{
	public static void main(String[] args) {
		World world = new World();
		
		System.out.println("Grid Rows:" + world.grid.length);
		System.out.println("Grid Columns:" + world.grid[0].length);
		
		
		System.out.println("Social Life Simulator");
		System.out.println("New world successfully created!");
	}
}
