# Maximum Difference Between Two Elements

Find the maximum value of `arr[j] - arr[i]` such that `j > i` and `arr[j] > arr[i]`. In other words, the larger element must appear **after** the smaller one. If no such pair exists, the answer is `-1`.

## Examples

| Input | Output | Explanation |
|---|---|---|
| `[2, 3, 10, 6, 4, 8, 1]` | `8` | `10 - 2` |
| `[4, 3, 3, 2, 1]` | `-1` | No larger element appears after a smaller one |

## Approach 1: Brute Force

Compare every element with each element that comes after it, and keep the largest positive difference.

```java
int max = -1;
for (int i = 0; i < arr.length; i++) {
    for (int j = arr.length - 1; j > i; j--) {
        if (arr[j] > arr[i]) {
            max = Math.max(max, arr[j] - arr[i]);
        }
    }
}
System.out.println(max);
```

- **Time complexity:** O(n²)
- **Space complexity:** O(1)

## Approach 2: Track the Minimum (Optimal)

For each element, the best difference ending there uses the smallest value seen before it. So a single pass is enough.

1. Set `mini` to the first element and `ans` to `-1`.
2. Traverse the array from the second element.
3. If the current element is less than or equal to `mini`, update `mini`.
4. Otherwise, update `ans` with the larger of `ans` and `arr[i] - mini`.

```java
package arrays;

public class DifferenceArray {
    public static void main(String[] args) {
        int[] arr = {4, 3, 3, 2, 1};

        int mini = arr[0];
        int ans = -1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] <= mini) {
                mini = arr[i];
            } else {
                ans = Math.max(ans, arr[i] - mini);
            }
        }

        System.out.println(ans); // -1
    }
}
```

- **Time complexity:** O(n)
- **Space complexity:** O(1)

## Dry Run

Input: `[2, 3, 10, 6, 4, 8, 1]`

| i | arr[i] | mini | ans |
|---|---|---|---|
| start | 2 | 2 | -1 |
| 1 | 3 | 2 | 1 |
| 2 | 10 | 2 | 8 |
| 3 | 6 | 2 | 8 |
| 4 | 4 | 2 | 8 |
| 5 | 8 | 2 | 8 |
| 6 | 1 | 1 | 8 |


## How to Run

Run these from the folder containing `DifferenceArray.java`:

```bash
javac -d . DifferenceArray.java
java arrays.DifferenceArray
```
