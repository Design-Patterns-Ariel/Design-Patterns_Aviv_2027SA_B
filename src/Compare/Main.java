package Compare;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {
    static void main() {
        int size = 5;
        Random rd = new Random();

        Student[] students = new Student[size];
        for (int i = 0; i < size; i++) {
            students[i] = new Student(rd.nextInt(0, 2), rd.nextInt(0, 2), rd.nextDouble(18, 35));
        }
//        for (int i = 0; i < size; i++) {
//            System.out.printf("( Grade %d Avg %.2f )", students[i].getGrade(), students[i].getAvg());
//        }
////        sortGrade(students);
//        Arrays.sort(students);
//
//        System.out.println("\n----------- Sort Compare.Student (Avg) -------------------------");
//        for (int i = 0; i < size; i++) {
//            System.out.printf("( Grade %d Avg %.2f )", students[i].getGrade(), students[i].getAvg());
//        }
//        sortAvg(students);
//
//        for (int i = 0; i < size; i++) {
//            System.out.printf("( Grade %d Avg %.2f )", students[i].getGrade(), students[i].getAvg());
//        }
//        System.out.println();
//
//
//        System.out.println("----------- Sort Number -------------------------");
//        int[] numbers = new int[size];
//        for (int i = 0; i < size; i++) {
//            numbers[i] = new Random().nextInt(0, 101);
//        }
//        System.out.println(Arrays.toString(numbers));
//
//        Arrays.sort(numbers);
//
//        System.out.println(Arrays.toString(numbers));


        ArrayList<Student> studentsList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            studentsList.add(new Student(rd.nextInt(0, 2), rd.nextInt(0, 2), rd.nextDouble(18, 35)));
        }
        System.out.println("----------------------------------------");
        for (int i = 0; i < size; i++) {
            System.out.printf("( Grade %d Avg %.2f Age %.2f)", studentsList.get(i).getGrade(), studentsList.get(i).getAvg(), studentsList.get(i).getAge());
        }
        System.out.println();

        Comparator<Student> ICompareGrade = new GradeComparator();
        GradeComparator compareGrade = new GradeComparator();

//        compareGrade.compare(studentsList.get(0),studentsList.get(1));

        Comparator<Student> ICompareAvg = new AvgComparator();
        AvgComparator compareAvg = new AvgComparator();

        AgeComparator compareAge= new AgeComparator();
        Comparator<Student> ICompareGradeThenAvg = new GradeComparator().thenComparing(compareAvg).thenComparing(compareAge);

        Collections.sort(studentsList, ICompareGradeThenAvg);

        for (int i = 0; i < size; i++) {
            System.out.printf("( Grade %d Avg %.2f Age %.2f)", studentsList.get(i).getGrade(), studentsList.get(i).getAvg(), studentsList.get(i).getAge());
        }
    }

    private static void sortGrade(Student[] students) {
        for (int i = 0; i < students.length; i++) {
            for (int j = 0; j < students.length - 1; j++) {
                if (students[j].getGrade() > students[j + 1].getGrade()) {
                    int index = j;
                    swap(students, index);
                }
            }
        }
    }

    private static void sortAvg(Student[] students) {
        for (int i = 0; i < students.length; i++) {
            for (int j = 0; j < students.length - 1; j++) {
                if (students[j].getAvg() > students[j + 1].getAvg()) {
                    int index = j;
                    swap(students, index);
                }
            }
        }
    }

    private static void swap(Student[] students, int index) {
        Student temp = students[index];
        students[index] = students[index + 1];
        students[index + 1] = temp;

    }
}

class Student implements Comparable<Student> {

    private int grade;
    private double avg;
    private double age;

    public Student(int grade, double avg, double age) {
        this.grade = grade;
        this.avg = avg;
        this.age = age;
    }

    public int getGrade() {
        return grade;
    }

    public double getAvg() {
        return avg;
    }

    public double getAge() {
        return age;
    }

    @Override
    public int compareTo(Student o) {
//        if(this.grade<o.getGrade())
//            return -1;
//        if(this.grade>o.getGrade())
//            return 1;
//        return 0;

        return this.grade - o.getGrade();
    }
}


class GradeComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return o1.getGrade() - o2.getGrade();
    }
}

class AvgComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return (int) (o1.getAvg() - o2.getAvg());
    }
}

class AgeComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return (int) (o1.getAge() - o2.getAge());
    }
}

