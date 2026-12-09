/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.javafxscore;
/**
 *
 * @author user
 */
public class Score {
    private int chinese;
    private int english;
    private int math;

    public void setScores(int a, int b, int c) {
        this.chinese = a;
        this.english = b;
        this.math = c;
    }

    public double getAverage() {
        return (chinese + english + math) / 3.0;
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) {
            return "A";
        } else if (avg >= 80) {
            return "B";
        } else if (avg >= 70) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {
        Score s = new Score();
        s.setScores(80, 90, 70);
        System.out.println("平均 " + s.getAverage() + "，等第 " + s.getGrade());
    }
    
}
