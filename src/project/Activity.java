
package project;


class Activity {
        private String name;
    private String category;
    private String location;
    private String time;
    private int DateInMonth;
    private boolean isAvailable;
    private boolean isRiyadhSeason;
    private String ageGroup; 

    public Activity(String name, String category, String location, String time,
                    int DateInMonth, boolean isAvailable, boolean isRiyadhSeason, String ageGroup) {
        setName(name);
        setCategory(category);
        setLocation(location);
        setTime(time);
        setMonth(DateInMonth);
        setAvailable(isAvailable);
        setRiyadhSeason(isRiyadhSeason);
        setAgeGroup(ageGroup);
    }

    public Activity() {
    }


    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getLocation() {
        return location;
    }

    public String getTime() {
        return time;
    }

    public int getDateInMonth() {
        return DateInMonth;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public boolean isRiyadhSeason() {
        return isRiyadhSeason;
    }

    public String getAgeGroup() {
        return ageGroup;
    }

   
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("اسم النشاط لا يمكن أن يكون فارغاً");
        this.name = name;
    }

    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty())
            throw new IllegalArgumentException("الفئة لا يمكن أن تكون فارغة");
        this.category = category;
    }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty())
            throw new IllegalArgumentException("الموقع لا يمكن أن يكون فارغاً");
        this.location = location;
    }

    public void setTime(String time) {
        if (time == null || time.trim().isEmpty())
            throw new IllegalArgumentException("الوقت لا يمكن أن يكون فارغاً");
        this.time = time;
    }

    public void setMonth(int DateInMonth) {
        if (DateInMonth < 1 || DateInMonth > 12)
            throw new IllegalArgumentException("الشهر يجب أن يكون بين 1 و 12");
        this.DateInMonth = DateInMonth;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void setRiyadhSeason(boolean isRiyadhSeason) {
        this.isRiyadhSeason = isRiyadhSeason;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    @Override
    public String toString() {
        return "اسم الفعالية: " + name +
               "\nالفئة: " + category +
               "\nالموقع: " + location +
               "\nالوقت: " + time +
               "\n تاريخ الفعالية (الشهر): " + DateInMonth +
               "\nهل هي متاحة؟ " + (isAvailable ? "نعم" : "لا") +
               "\nالفعالية ضمن موسم الرياض؟" + (isRiyadhSeason ? "نعم" : "لا") +
               "\nالفئة العمرية: " + ageGroup;
    }
}
