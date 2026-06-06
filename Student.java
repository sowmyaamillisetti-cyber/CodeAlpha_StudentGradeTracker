public class Student {

    String name;
    int[] marks;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public int calculateTotal() {

        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    public double calculateAverage() {
        return (double) calculateTotal() / marks.length;
    }

    public int highestMark() {

        int max = marks[0];

        for (int mark : marks) {
            if (mark > max) {
                max = mark;
            }
        }

        return max;
    }

    public int lowestMark() {

        int min = marks[0];

        for (int mark : marks) {
            if (mark < min) {
                min = mark;
            }
        }

        return min;
    }

    public String calculateGrade() {

        double avg = calculateAverage();

        if (avg >= 90)
            return "A+";
        else if (avg >= 80)
            return "A";
        else if (avg >= 70)
            return "B";
        else if (avg >= 60)
            return "C";
        else
            return "D";
    }
}