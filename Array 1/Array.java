class Student {
    int roll;
    String name;
}

public class Array {
    public static void main(String[] args) {
        int nums[][] = new int[3][4];

        for (int i=0;i<nums.length;i++) {
            for(int j=0;j<nums[i].length;j++){
                nums[i][j] = (int)(Math.random()*10);
            }
        }
        System.out.println("Printing using normal for loop:");
        for (int i=0;i<nums.length;i++) {
            for(int j=0;j<nums[i].length;j++){
                System.out.print(nums[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Printing using for each loop:");
        for(int n[]:nums){
            for(int m:n){
                System.out.print(m+" ");
            }
            System.out.println();
        }
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.name = "Dhiraj";
        s1.roll = 13;

        s2.name = "Sharad";
        s2.roll = 20;

        s3.name = "Sahil";
        s3.roll = 19;

        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (Student stud : students) {
            System.out.println(stud.roll + ":" + stud.name);
        }
    }
}
