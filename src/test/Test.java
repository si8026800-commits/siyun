package test;

public class Test {
    public static void main(String[] args) {
        String[] nameArr = new String[] {"박경은", "이시윤", "송동욱"};
        for (int i = 0; i < nameArr.length; i++){
            System.out.println(i+1 + "번째 학생: " + nameArr[i]);
        }
    }
}
