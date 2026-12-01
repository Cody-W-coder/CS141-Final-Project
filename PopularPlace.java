package cs141finalproject;

import java.util.ArrayList;

public class PopularPlace {

    public int x;
    public int y;
    public int popularity;
    public ArrayList<Integer> history;

    public PopularPlace(int startX, int startY, int startPopularity) {
        x = startX;
        y = startY;
        popularity = startPopularity;
        history = new ArrayList<Integer>();
        history.add(popularity);
    }

    public int changePopularity(int change) {
        popularity += change;

        if (popularity > 100) {
            popularity = 100;
        } else if (popularity < 0) {
            popularity = 0;
        }

        history.add(popularity);
        return popularity;
    }

    public int averagePopularity() {
        int total = 0;

        for (int i = 0; i < history.size(); i++) {
            total += history.get(i);
        }

        return total / history.size();
    }
}
