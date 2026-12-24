import java.util.Arrays;

/**
 * 冒泡排序示例
 */
public class BubbleSort {

    /**
     * 冒泡排序（升序）
     * 原理：相邻元素两两比较，把较大的元素逐步"冒泡"到数组末尾。
     * 优化：如果某一轮没有发生交换，说明已经有序，提前结束。
     *
     * @param arr 待排序数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 标记本轮是否发生交换
            // 每轮把未排序部分的最大值冒泡到末尾，末尾已排好 i 个，所以比较到 n-1-i
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // 没有交换，说明已经有序，提前退出
            if (!swapped) {
                break;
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
