import java.util.Arrays;

/**
 * 冒泡排序（Bubble Sort）Java 实现
 * 时间复杂度：最坏/平均 O(n^2)，最好 O(n)（已有序时，配合提前退出优化）
 * 空间复杂度：O(1)，原地排序
 * 稳定性：稳定排序
 */
public class BubbleSort {

    /**
     * 冒泡排序方法（带提前退出优化）
     *
     * @param arr 待排序的整型数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return; // 空数组或只有一个元素，无需排序
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 标记本轮是否发生交换

            // 每轮把当前未排序部分的最大值"冒泡"到末尾
            // 已经排好序的尾部 i 个元素无需再比较
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻两个元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // 如果本轮没有发生任何交换，说明数组已经有序，提前结束
            if (!swapped) {
                break;
            }
        }
    }

    // 测试主方法
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("排序前: " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("排序后: " + Arrays.toString(arr));

        // 边界情况测试
        int[] empty = {};
        bubbleSort(empty);
        System.out.println("空数组: " + Arrays.toString(empty));

        int[] sorted = {1, 2, 3, 4, 5};
        bubbleSort(sorted);
        System.out.println("已有序: " + Arrays.toString(sorted));
    }
}
