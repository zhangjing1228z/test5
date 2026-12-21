import java.util.Arrays;

/**
 * 冒泡排序示例
 */
public class BubbleSort {

    /**
     * 冒泡排序（升序），带提前退出优化
     * 原理：相邻元素两两比较，每轮把最大的元素"冒泡"到末尾；
     *      若某一轮没有发生交换，说明已经有序，提前结束。
     *
     * @param arr 待排序数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 本轮是否发生交换
            // 每轮比较范围缩小：末尾 i 个元素已就位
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
                break; // 没有交换，已经有序
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("排序前: " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("排序后: " + Arrays.toString(arr));
    }
}
