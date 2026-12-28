import java.util.Arrays;

/**
 * 冒泡排序（Bubble Sort）
 * 基本思想：重复地比较相邻元素，如果顺序错误就交换它们，
 * 每一轮会把当前未排序部分的最大值"冒泡"到末尾。
 */
public class BubbleSort {

    /**
     * 冒泡排序方法（升序）
     * @param arr 待排序的整型数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return; // 空数组或单元素无需排序
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 优化：本轮若无交换说明已有序，提前结束
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    // 测试
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("排序前: " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("排序后: " + Arrays.toString(arr));
    }
}
