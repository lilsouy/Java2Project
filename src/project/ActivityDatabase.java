
package project;

import java.util.ArrayList;

public class ActivityDatabase {
  private static ArrayList<Activity> allActivities = new ArrayList<>();

    public static void addActivity(Activity activity) {
        allActivities.add(activity);
    }

    
    public static ArrayList<Activity> getAllActivities() {
        return allActivities;
    }

    public static void printAllActivities() {
        if (allActivities.isEmpty()) {
            System.out.println("لا توجد فعاليات مسجلة حالياً.");
            
        }

        System.out.println("جميع الفعاليات المتاحة في النظام:");
        for (Activity a : allActivities) {
            System.out.println(a);
            System.out.println("----------------------------");
        }
    }
    public static String getAllActivitiesAsString() {
        String activitiesString = "كل الفعاليات:\n";
        for (Activity a : allActivities) {
            activitiesString += a.toString() + "\n------------------\n";
    }

    return activitiesString;
}
}
