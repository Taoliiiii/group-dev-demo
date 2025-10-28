package ArrayDemo;

import java.util.Random;

public class ArrayText3 {
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{4,5,6,7,8},{9},{10,11,12,13} };//写一个静态的二维数组
        System.out.println("原始二维数组：");
        printArray(arr);
        System.out.println("===================================");
        start(arr);//调用start方法
    }
    public static void start(int[][] a) {
        //实现二维数组中元素的随机打乱
        //先将二维数组中的元素个数统计出来
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            count += a[i].length;
        }
        //创建一个一维数组，用于存储二维数组中的元素
        int[] flatArray = new int[count];
        //遍历二维数组，将元素存入一维数组中
        int index = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                flatArray[index++] = a[i][j];
            }
        }
        //打乱一维数组中的元素
        Random r = new Random();
        for (int i = 0; i <index; i++) {
            int temp = flatArray[i];
            int c=r.nextInt(index);
            flatArray[i] = flatArray[c];
            flatArray[c] = temp;
        }
        //创建一个新的二维数组，用于存储打乱后的元素
        //行数和列数都可以变化，每行至少有一个元素
        //确定行数
        int newrows = r.nextInt(flatArray.length)+1;
        //构建新的二维数组
        int [][] newArray = new int[newrows][];
        int elementIndex = 0;
        for (int i = 0; i < newrows; i++) {
            int remainelements=count-elementIndex;//剩余元素个数
            int remainrows=newrows-i;//剩余行数
            //确认当前行的列数
            int cols;
            if(i==newrows-1){
                cols=remainelements;
            }
            else{
                cols=r.nextInt(remainelements-remainrows+1)+1;
            }
            newArray[i]=new int[cols];//创建当前行
            for (int j = 0; j < cols; j++) {
                newArray[i][j]=flatArray[elementIndex++];//填充元素
            }
        }
        //输出结果
        System.out.println("打乱后的二维数组：");
        printArray(newArray);
    }
    public static void printArray(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
