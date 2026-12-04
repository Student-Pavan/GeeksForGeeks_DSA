## 01. Maximum Stone Removal

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/maximum-stone-removal-1662179442/1)

### Problem Description

**Task:** Given an 2D array of non-negative integers stones[][] where stones[i] = [x_i , y_i] represents the location of the ith stone on a 2D plane, the task is to return the maximum possible number of stones that you can remove.A stone can be removed if it shares either the same row or the same column as another stone that has not been removed.Note: Each coordinate point may have at most one stone.Examples:Input: stones[][] = [[0, 0], [0, 1], [1, 0], [1, 2], [2, 1], [2, 2]]Output: 5Explanation: One way to remove 5 stones is as follows:
1. Remove stone [2, 2] because it shares the same row as [2, 1].
2. Remove stone [2, 1] because it shares the same column as [0, 1].
3. Remove stone [1, 2] because it shares the same row as [1, 0].
4. Remove stone [1, 0] because it shares the same column as [0, 0].
5. Remove stone [0, 1] because it shares the same row as [0, 0].
Stone [0, 0] cannot be removed since it does not share any row/column with another stone still on the plane.Input: stones[][] = [[0, 0], [0, 2], [1, 1], [2, 0], [2, 2]]Output: 3Explanation: One way to remove 3 stones is as follows:1. Remove stone [2, 2] because it shares the same row as [2, 0].2. Remove stone [2, 0] because it shares the same column as [0, 0].3. Remove stone [0, 2] because it shares the same row as [0, 0].Stones [0, 0] and [1, 1] cannot be removed since they do not share any row/column with another stone still on the plane.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(n)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-04 22:55:39
- **Status:** Correct
- **Marks:** 0

```java
class Solution {

  int parent[];
  int size[];

  private int find(int x) {
    if (parent[x] != x)
      parent[x] = find(parent[x]);

    return parent[x];
  }
  private boolean union(int u, int v) {
    int pu = find(u);
    int pv = find(v);

    if (pu == pv)
      return false;

    if (size[pu] < size[pv]) {
      parent[pu] = pv;
      size[pv] += size[pu];
    } else {
      parent[pv] = pu;
      size[pu] += size[pv];
    }
    return true;
  }
  public int maxRemove(int[][] stones) {
    // Code here
    int max = 10001;
    parent = new int[2 * max];
    size = new int[2 * max];

    for (int i = 0; i < 2 * max; i++) {
      parent[i] = i;
      size[i] = 1;
    }

    boolean used[] = new boolean[2 * max];
    for (int[] stone : stones) {
      int row = stone[0];
      int col = stone[1]+max;

      union(row, col);
      used[row] = true;
      used[col] = true;
    }

    int components = 0;

    for (int i = 0; i < 2 * max; i++) {
      if (used[i] && find(i) == i)
        components++;
    }
    return stones.length - components;
  }
};
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-04 19:41:01
- **Status:** Correct
- **Marks:** 4

```java
class Solution {

  int parent[];
  int size[];

  private int find(int x) {
    if (parent[x] != x)
      parent[x] = find(parent[x]);

    return parent[x];
  }
  private boolean union(int u, int v) {
    int pu = find(u);
    int pv = find(v);

    if (pu == pv)
      return false;

    if (size[pu] < size[pv]) {
      parent[pu] = pv;
      size[pv] += size[pu];
    } else {
      parent[pv] = pu;
      size[pu] += size[pv];
    }
    return true;
  }
  public int maxRemove(int[][] stones) {
    // Code here
    int max = 10001;
    parent = new int[2 * max];
    size = new int[2 * max];

    for (int i = 0; i < 2 * max; i++) {
      parent[i] = i;
      size[i] = 1;
    }

    boolean used[] = new boolean[2 * max];
    for (int[] stone : stones) {
      int row = stone[0];
      int col = stone[1]+max;

      union(row, col);
      used[row] = true;
      used[col] = true;
    }

    int components = 0;

    for (int i = 0; i < 2 * max; i++) {
      if (used[i] && find(i) == i)
        components++;
    }
    return stones.length - components;
  }
};
```

*Generated on: 12/4/2026, 11:00:26 PM*