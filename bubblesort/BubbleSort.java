import java.util.Arrays;

/**
 * 冒泡排序（Bubble Sort）示例
 * 基本思想：重复地比较相邻元素，若顺序错误则交换，
 * 每一轮会把当前未排序部分的最大值"冒泡"到末尾。
 * 时间复杂度：平均 O(n^2)，最好 O(n)（加提前退出优化后），最坏 O(n^2)
 * 空间复杂度：O(1)，是稳定排序
 */
public class BubbleSort {

    /**
     * 冒泡排序方法（带 swapped 提前退出优化）
     * @param arr 待排序的整型数组（原地排序）
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return; // 空数组或单元素无需排序
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 记录本轮是否发生交换

            // 每轮结束后末尾 i 个元素已就位，故只需比较到 n-1-i
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // 若本轮没有交换，说明已经有序，提前结束
            if (!swapped) {
                break;
            }
        }
    }

    // 测试入口
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("排序前: " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("排序后: " + Arrays.toString(arr));
    }
}
