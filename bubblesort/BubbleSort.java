import java.util.Arrays;

/**
 * 冒泡排序（Bubble Sort）示例
 *
 * 基本思想：
 *   重复地遍历数组，每次比较相邻的两个元素，
 *   如果顺序错误就交换它们。每一轮遍历都会把当前
 *   未排序部分的最大值"冒泡"到末尾。
 *
 * 时间复杂度：最坏/平均 O(n^2)，最好 O(n)（已有序且使用提前退出优化）
 * 空间复杂度：O(1)（原地排序）
 * 稳定性：稳定排序
 */
public class BubbleSort {

    /**
     * 冒泡排序方法（升序），带"提前退出"优化。
     * 若某一轮遍历没有发生任何交换，说明数组已经有序，直接结束。
     *
     * @param arr 待排序的整型数组（为 null 或空数组时直接返回）
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        int n = arr.length;
        // 外层循环：每完成一轮，末尾就多一个已排好的元素
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 优化标志：本轮是否发生过交换

            // 内层循环：只需比较到 n-1-i，因为后面 i 个元素已就位
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // 本轮没有交换，数组已经有序，提前结束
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
        int[] single = {1};
        int[] sorted = {1, 2, 3, 4};
        int[] reversed = {5, 4, 3, 2, 1};

        bubbleSort(empty);
        bubbleSort(single);
        bubbleSort(sorted);
        bubbleSort(reversed);

        System.out.println("空数组:   " + Arrays.toString(empty));
        System.out.println("单元素:   " + Arrays.toString(single));
        System.out.println("已有序:   " + Arrays.toString(sorted));
        System.out.println("逆序:     " + Arrays.toString(reversed));
    }
}
