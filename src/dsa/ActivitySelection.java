package dsa;

import java.util.ArrayList;

public class ActivitySelection {
    public static class Activity {
        public String name;
        public int start;
        public int finish;

        public Activity(String name, int start, int finish) {
            this.name = name;
            this.start = start;
            this.finish = finish;
        }

        @Override
        public String toString() {
            return name + " (" + start + " - " + finish + ")";
        }
    }

    public ArrayList<Activity> selectActivities(ArrayList<Activity> activities) {
        ArrayList<Activity> selected = new ArrayList<>();
        if (activities == null || activities.isEmpty()) {
            return selected;
        }
        activities.sort((a, b) -> Integer.compare(a.finish, b.finish));
        Activity lastSelected = activities.get(0);
        selected.add(lastSelected);
        for (int i = 1; i < activities.size(); i++) {
            Activity current = activities.get(i);
            if (current.start >= lastSelected.finish) {
                selected.add(current);
                lastSelected = current;
            }
        }
        return selected;
    }
}
