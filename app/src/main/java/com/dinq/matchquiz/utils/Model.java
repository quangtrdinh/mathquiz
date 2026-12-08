package com.dinq.matchquiz.utils;

public class Model {
    String answer;
    String f61id;
    String number1;
    String number2;
    String op1;
    String op2;
    String op3;
    String op4;
    String sign;

    public String getId() {
        return this.f61id;
    }

    public void setId(String id) {
        this.f61id = id;
    }

    public String getSign() {
        return this.sign;
    }

    public void setSign(String sign2) {
        this.sign = sign2;
    }

    public String getNumber1() {
        return this.number1;
    }

    public void setNumber1(String number12) {
        this.number1 = number12;
    }

    public String getNumber2() {
        return this.number2;
    }

    public void setNumber2(String number22) {
        this.number2 = number22;
    }

    public String getAnswer() {
        return this.answer;
    }

    public void setAnswer(String answer2) {
        this.answer = answer2;
    }

    public String getOp1() {
        return this.op1;
    }

    public void setOp1(String op12) {
        this.op1 = op12;
    }

    public String getOp2() {
        return this.op2;
    }

    public void setOp2(String op22) {
        this.op2 = op22;
    }

    public String getOp3() {
        return this.op3;
    }

    public void setOp3(String op32) {
        this.op3 = op32;
    }

    public String getOp4() {
        return this.op4;
    }

    public void setOp4(String op42) {
        this.op4 = op42;
    }
}
