import java.util.Arrays;

/**
 * 冒泡排序示例
 */
public class BubbleSortDemo {

    /**
     * 冒泡排序方法（升序）
     * 基本思想：相邻两个元素比较，把较大的往后“冒泡”，每轮确定一个最大值。
     * 优化：如果某一轮没有发生交换，说明已经有序，提前结束。
     *
     * @param arr 待排序数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        int n = arr.length;
        // 外层循环：最多进行 n-1 轮
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 标记本轮是否发生交换

            // 内层循环：每轮把未排序部分的最大值冒泡到末尾
            // 已排好的尾部有 i 个元素，所以比较到 n-1-i
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // 本轮没有交换，说明数组已经有序，提前退出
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
