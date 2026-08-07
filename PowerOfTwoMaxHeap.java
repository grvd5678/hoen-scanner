import java.util.ArrayList;
import java.util.NoSuchElementException;

public class PowerOfTwoMaxHeap {
    private final int childExponent;
    private final int numChildren; // 2^childExponent
    private final ArrayList<Integer> heap;

    /**
     * Constructor for the Power of Two Max Heap.
     * @param childExponent The exponent 'x' where each parent has 2^x children.
     */
    public PowerOfTwoMaxHeap(int childExponent) {
        if (childExponent < 0) {
            throw new IllegalArgumentException("Child exponent must be non-negative.");
        }
        this.childExponent = childExponent;
        this.numChildren = 1 << childExponent; // Equivalent to 2^childExponent
        this.heap = new ArrayList<>();
    }

    /**
     * Inserts a value into the max heap.
     * @param value The integer value to insert.
     */
    public void insert(int value) {
        heap.add(value);
        siftUp(heap.size() - 1);
    }

    /**
     * Removes and returns the maximum element (the root) from the heap.
     * @return The max value.
     */
    public int popMax() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        int maxValue = heap.get(0);
        int lastValue = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastValue);
            siftDown(0);
        }

        return maxValue;
    }

    /**
     * Sifts an element up to maintain max heap property.
     */
    private void siftUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) >> childExponent; // Fast division by 2^childExponent
            if (heap.get(index) > heap.get(parentIndex)) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    /**
     * Sifts an element down to maintain max heap property.
     */
    private void siftDown(int index) {
        int size = heap.size();

        while (true) {
            int maxChildIndex = -1;
            int maxChildValue = heap.get(index);

            // First child index: numChildren * index + 1
            int firstChildIndex = (index << childExponent) + 1;
            int lastChildIndex = Math.min(firstChildIndex + numChildren, size);

            // Find the maximum among all 2^x children
            for (int i = firstChildIndex; i < lastChildIndex; i++) {
                if (heap.get(i) > maxChildValue) {
                    maxChildValue = heap.get(i);
                    maxChildIndex = i;
                }
            }

            // If a child is larger than parent, swap and continue
            if (maxChildIndex != -1) {
                swap(index, maxChildIndex);
                index = maxChildIndex;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    // MAIN METHOD TO TEST IN VS CODE
    public static void main(String[] args) {
        // Create a heap where each parent has 2^2 = 4 children
        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(2);

        heap.insert(10);
        heap.insert(50);
        heap.insert(30);
        heap.insert(100);

        System.out.println("Max element: " + heap.popMax()); // Should print 100
        System.out.println("Next max: " + heap.popMax());    // Should print 50
    }
}