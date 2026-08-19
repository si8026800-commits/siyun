package test;

public class N4 {
    public static void main(String[] args) {
        int[] score = {90, 100, 54, 66, 88, 77};
        double a = 0;
        for (int i = 0; i < score.length; i++) {
            a += score[i];
        }
        System.out.println("평균: " + a / score.length);
        System.out.println("총점: " + (int)a);
    }
}