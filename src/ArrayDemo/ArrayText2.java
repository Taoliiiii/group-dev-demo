package ArrayDemo;

import java.util.*;

public class ArrayText2 {
        public static void main(String[] args) {
            int[][] arr = {{1, 2, 3}, {4, 5, 11}, {6, 7, 8, 9}};

            // 计算总元素个数
            int totalElements = 0;
            for (int i = 0; i < arr.length; i++) {
                totalElements += arr[i].length;
            }

            // 将二维数组扁平化到一维数组
            int[] flatArray = new int[totalElements];
            int index = 0;
            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[i].length; j++) {
                    flatArray[index++] = arr[i][j];
                }
            }

            // 使用 Fisher-Yates 算法随机打乱一维数组
            Random random = new Random();
            for (int i = flatArray.length - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                // 交换元素
                int temp = flatArray[i];
                flatArray[i] = flatArray[j];
                flatArray[j] = temp;
            }

            // 重新构建新的二维数组结构（行数和列数都可以变化）
            Random structRandom = new Random();
            // 随机确定新行数（1到总元素数之间）
            int newRows = structRandom.nextInt(arr.length) + 1;
            int[][] newArr = new int[newRows][];

            // 重新分配元素到新结构
            int elementIndex = 0;
            for (int i = 0; i < newRows; i++) {
                // 计算剩余元素和剩余行数
                int remainingElements = totalElements - elementIndex;
                int remainingRows = newRows - i;

                // 确定当前行的列数
                int cols;
                if (i == newRows - 1) {
                    // 最后一行使用所有剩余元素
                    cols = remainingElements;
                } else {
                    // 中间行随机分配列数，但保证后续每行至少有一个元素
                    cols = structRandom.nextInt(remainingElements - remainingRows + 1) + 1;
                }

                // 创建当前行并填充元素
                newArr[i] = new int[cols];
                for (int j = 0; j < cols; j++) {
                    newArr[i][j] = flatArray[elementIndex++];
                }
            }

            // 输出结果
            for (int i = 0; i < newArr.length; i++) {
                System.out.print("[");
                for (int j = 0; j < newArr[i].length; j++) {
                    System.out.print(newArr[i][j]);
                    if (j < newArr[i].length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println("]");
            }
        }
    }
