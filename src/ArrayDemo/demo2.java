package ArrayDemo;

import java.util.Scanner;

public class demo2 {
    public static void main(String[] args) {
        getArrayInfo(10);
    }
    //定义一个方法完成数组的输入，并求总值，及其最大最小值
    public static void getArrayInfo(int a) {
        double[] arr = new double[a];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            //请输入第{i+1}个元素：
            System.out.println("请输入第" + (i + 1) + "个元素：");
            arr[i] = sc.nextDouble();
        }
        double sum = arr[0];
        double max = arr[0];
        double min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            sum += arr[i];
            double temp = arr[i];
            if (temp>max) {
                max = temp;
        }
            if ( temp < min) {
                min = temp;
            }
        }
        System.out.println("数组元素的和为：" + sum);
        System.out.println("数组元素中的平均值为：" + sum / arr.length);
        System.out.println("数组元素中的最大值为：" + max);
        System.out.println("数组元素中的最小值为：" + min);
        sc.close();
    }
}
