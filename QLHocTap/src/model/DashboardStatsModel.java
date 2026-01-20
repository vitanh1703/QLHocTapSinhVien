package model;

public class DashboardStatsModel {
    private int totalStudents;
    private int totalTeachers;
    private int totalCourseSections;
    private String currentSemester;

    public DashboardStatsModel() {}

    public DashboardStatsModel(int totalStudents, int totalTeachers, int totalCourseSections, String currentSemester) {
        this.totalStudents = totalStudents;
        this.totalTeachers = totalTeachers;
        this.totalCourseSections = totalCourseSections;
        this.currentSemester = currentSemester;
    }

    public int getTotalStudents() {
        return totalStudents; 
    }
    
    public void setTotalStudents(int totalStudents) { 
        this.totalStudents = totalStudents; 
    }

    public int getTotalTeachers() { 
        return totalTeachers; 
    }
    
    public void setTotalTeachers(int totalTeachers) { 
        this.totalTeachers = totalTeachers; 
    }

    public int getTotalCourseSections() { 
        return totalCourseSections; 
    }
    
    public void setTotalCourseSections(int totalCourseSections) { 
        this.totalCourseSections = totalCourseSections; 
    }

    public String getCurrentSemester() { 
        return currentSemester; 
    }
    
    public void setCurrentSemester(String currentSemester) { 
        this.currentSemester = currentSemester; 
    }
}
