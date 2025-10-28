package ArrayDemo;

public class ArrayText1 {
    public static void main(String[] args) {
        code();
    }
    public static void code() {
        //做一副牌，将54张牌存入一个数组中
        //创建一个动态初始化数组
        String[] arr = new String[54];
        //分别用两个数组来存储花色和点数
        String[] colors = {"♦", "♣", "♥", "♠"};
        //3在前
        String[] numbers = {"3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A", "2"};
        //分别组合
        int index = 0;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < colors.length; j++) {
                 arr[index++]=colors[j]+numbers[i];//arr[index] = colors[j] + numbers[i];//将花色和点数相组合
                //也可以这样一步到位                  //index++;//下一个索引
            }
        }
        //存储大小王
        arr[index++]="小王";
        arr[index]="大王";
        //遍历数组打印新牌
        System.out.println("新牌：");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        //洗牌
        for (int i = 0; i < arr.length; i++) {
             int j = (int)(Math.random()*arr.length);
             String temp = arr[i];
             arr[i] = arr[j];
             arr[j] = temp;
        }
        System.out.println("洗牌后：");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
