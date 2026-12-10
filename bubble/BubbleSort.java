import java.util.Arrays;

/**
 * 冒泡排序（Bubble Sort）
 * 思路：相邻两个元素比较，若顺序错误则交换；
 *      每一轮会把当前未排序部分的最大值"冒泡"到末尾。
 * 时间复杂度：最坏/平均 O(n^2)，最好 O(n)（已有序时）
 * 空间复杂度：O(1)，原地排序；是稳定排序。
 */
public class BubbleSort {

    /**
     * 对整型数组进行升序冒泡排序（带提前退出优化）。
     *
     * @param arr 待排序数组（可为 null，null 时直接返回）
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        int n = arr.length;
        // lastSwap 记录上一轮最后一次交换的位置，
        // 该位置之后的元素已经有序，下一轮无需再比较到末尾。
        int lastSwap = n - 1;

        for (int i = n - 1; i > 0; i = lastSwap) {
            boolean swapped = false;
            int currentSwap = 0;

            for (int j = 0; j < i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                    currentSwap = j;
                }
            }

            // 本轮没有发生交换，说明数组已经有序，提前结束
            if (!swapped) {
                break;
            }
            lastSwap = currentSwap;
        }
    }

    // 简单测试
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 3, 7, 6, 8, 4, 0};
        System.out.println("排序前: " + Arrays.toString(arr));

        bubbleSort(arr);
        System.out.println("排序后: " + Arrays.toString(arr));

        // 边界情况测试
        int[] empty = {};
        int[] single = {1};
        int[] sorted = {1, 2, 3, 4};
        int[] reversed = {4, 3, 2, 1};
        int[] duplicates = {3, 1, 3, 2, 1};

        bubbleSort(empty);
        bubbleSort(single);
        bubbleSort(sorted);
        bubbleSort(reversed);
        bubbleSort(duplicates);

        System.out.println("空数组:   " + Arrays.toString(empty));
        System.out.println("单元素:   " + Arrays.toString(single));
        System.out.println("已有序:   " + Arrays.toString(sorted));
        System.out.println("逆序:     " + Arrays.toString(reversed));
        System.out.println("含重复:   " + Arrays.toString(duplicates));
    }
}
