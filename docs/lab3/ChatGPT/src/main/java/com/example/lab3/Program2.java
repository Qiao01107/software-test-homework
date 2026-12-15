package com.example.lab3;

/**
 * 实验三程序2：基本路径测试对象
 * 保留题目给出的业务逻辑。
 */
public class Program2 {

    public int T(int num, int k, boolean flag) {
        int p = 10;

        while (k > 0) {
            if (flag == true) {
                p = num - 10;
                break;
            } else {
                if (num % 3 == 0) {
                    p = p * 2;
                } else {
                    p = p + 5;
                }
            }

            k--;
        }

        return p;
    }
}
