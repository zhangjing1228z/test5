import java.util.Arrays;

/**
 * 冒泡排序（Bubble Sort）示例
 *
 * 基本思想：重复地比较相邻的两个元素，如果顺序错误就交换它们。
 * 每一轮遍历都会把当前未排序部分的最大值"冒泡"到末尾。
 *
 * 时间复杂度：最坏/平均 O(n^2)，最好 O(n)（已有序时配合 swapped 优化提前退出）
 * 空间复杂度：O(1)（原地排序）
 * 稳定性：稳定排序
 */
public class BubbleSort {

    /**
     * 冒泡排序方法（升序）
     * @param arr 待排序的整数数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        boolean swapped;

        // 外层循环控制趟数
        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            // 内层循环进行相邻元素比较和交换
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // 如果一趟下来没有发生交换，说明已经有序，提前结束
            if (!swapped) {
                break;
            }
        }
    }

    // 测试方法
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("排序前:");
        printArray(arr);

        bubbleSort(arr);

        System.out.println("\n排序后:");
        printArray(arr);
    }

    /**
     * 打印数组方法
     */
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
