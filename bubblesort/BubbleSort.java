import java.util.Arrays;

/**
 * 冒泡排序示例
 */
public class BubbleSort {

    /**
     * 冒泡排序方法（升序）
     * 原理：相邻两个元素比较，若前者大于后者则交换，
     * 每一轮把当前未排序部分的最大值"冒泡"到末尾。
     *
     * @param arr 待排序的整型数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        int n = arr.length;
        // 外层循环：共需 n-1 轮
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 优化：若某轮没有发生交换，说明已有序
            // 内层循环：每轮比较相邻元素，末尾 i 个已排好，无需再比较
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换 arr[j] 和 arr[j+1]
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
