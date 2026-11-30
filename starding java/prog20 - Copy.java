// class student {
//     int roll_no;
//     String name;
//     static String institute = "cybrom";

//     void setName(String n) {
//         name = n;
//     }

//     void setRoll_no(int roll) {
//         roll_no = roll;
//     }

//     public static void main(String[] args) {
//         student s1 = new student();
//         s1.setName("dikesh");
//         s1.setRoll_no(70);
//         System.out.println("name of student: " + s1.name);
//         System.out.println("roll number of student:"+s1.roll_no);
//     }
// }

//  class student{
//       int roll_no;
//       String name;
//       student(String n , int roll){
//         name =n;
//         roll_no=roll;

//       }
//        public static void main(String[] args) {
//         student s1=new student("anshul", 45);

//          System.out.println("name of student: " + s1.name);
//          System.out.println("roll number of student:"+s1.roll_no);
//       }

// }
 class student{
      int roll_no;
      String name;
      student(String name , int roll_no){
        this.name =name;
        this.roll_no=roll_no;

      }
       public static void main(String[] args) {
        student s1=new student("anshul", 45);

         System.out.println("name of student: " + s1.name);
         System.out.println("roll number of student:"+s1.roll_no);
      }

}