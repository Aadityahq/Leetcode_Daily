# **LeetCode 1203. Sort Items by Groups Respecting Dependencies**

Hard

Graph

Topological Sort

## **1. Understanding the problem**

We are given:

- `n`: Total number of items.
- `m`: Total number of groups.
- `group[i]`: The group to which item `i` belongs.
- `beforeItems[i]`: A list of items that must appear before item `i`.

We need to arrange all items in a particular order while satisfying **two conditions**:

1. All items belonging to the same group must appear together (consecutively).
2. If item `a` must come before item `b`, then `a` must appear before `b`.

If no valid ordering exists, return an empty array.

### **Example**

```
n = 8
m = 2

group = [-1,-1,1,0,0,1,0,-1]

beforeItems = [
    [],
    [6],
    [5],
    [6],
    [3,6],
    [],
    [],
    []
]
```

Here, we have 8 items and 2 existing groups.

Initially:

**Group distribution**

Group 0

Items: 3, 4, 6

Group 1

Items: 2, 5

No group

Items: 0, 1, 7

Notice that items `0`, `1`, and `7` have group `-1`.

**Important:** Every ungrouped item must be assigned its own unique group. Otherwise, we cannot guarantee that group-related items remain together.

For example:

```
group = [-1,-1,1,0,0,1,0,-1]
```

After assigning unique groups:

```
group = [2,3,1,0,0,1,0,4]
```

We now have 5 groups (0 to 4).

## **2. Approach: Topological Sorting (Kahn's Algorithm)**

This problem requires **two levels of Topological Sorting**.

Why two?

Because we have two different types of dependencies:

- Dependencies between individual items.
- Dependencies between groups.

We need to satisfy both.

### **Step 1: Create two directed graphs**

**Graph 1: Item-level graph**

If item `a` must come before item `b`, create an edge:

```
a → b
```

For example:

```
beforeItems[4] = [3, 6]
```

Means:

```
3 → 4
6 → 4
```

**Graph 2: Group-level graph**

If two items belong to different groups and one must come before the other, create a dependency between their groups.

For example:

```
Item 6 belongs to Group 0
Item 2 belongs to Group 1

beforeItems[2] = [5]
```

Since item 5 belongs to Group 1 too, this is an internal group dependency, not a group-level edge.

But if:

```
beforeItems[4] = [6]
```

and item 4 belongs to Group 0 and item 6 belongs to Group 0, again, this is an internal dependency.

We only add group edges when the two items belong to different groups.

### **Step 2: Topologically sort groups**

This determines the valid order in which groups can appear.

### **Step 3: Topologically sort items inside each group**

We independently sort the items belonging to each group, respecting their item-level dependencies.

### **Step 4: Combine the results**

Traverse groups in topological order and append their sorted items to the answer.

## **3. Java Solution**

```

class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create adjacency lists
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Step 3: Create indegree arrays
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 4: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item-level dependency
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group-level dependency
                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 5: Topological sort of groups
        List<Integer> sortedGroups =
            topologicalSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 6: Collect items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Step 7: Topological sort of items
        List<Integer> sortedItems =
            topologicalSort(itemGraph, itemIndegree);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Step 8: Store sorted items group-wise
        List<List<Integer>> sortedGroupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            sortedGroupItems.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            sortedGroupItems.get(group[item]).add(item);
        }

        // Step 9: Build final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : sortedGroups) {
            for (int item : sortedGroupItems.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] indegree
    ) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        // Add all nodes with indegree 0
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
}

```

## **4. Dry Run: How does the solution work?**

Let's understand the important steps.

### **Step A: Build the dependencies**

For the given example:

```
beforeItems[1] = [6]
beforeItems[2] = [5]
beforeItems[3] = [6]
beforeItems[4] = [3, 6]
```

The item dependencies become:

## **Item dependency graph**

Arrows indicate which item must appear first.

Illustrative dependencies; the actual graph also contains the edge 6 → 3 and 3 → 4, 6 → 4, 5 → 2.

### **Step B: Sort the groups**

Group dependencies are created only when the source and destination items belong to different groups.

The group-level topological sort produces a valid order of groups.

### **Step C: Sort the items**

We perform topological sorting on the complete item graph.

For example:

```
6 → 3 → 4
6 → 1
5 → 2
```

A valid item ordering is:

```
[6, 3, 4, 1, 5, 2, 0, 7]
```

### **Step D: Combine group-wise**

The final answer is:

```
[6, 3, 4, 1, 5, 2, 0, 7]
```

Check:

- Group 0: `[6, 3, 4]`
- Group 1: `[5, 2]`
- Group 2: `[0]`
- Group 3: `[1]`
- Group 4: `[7]`

All items of each group are together, and all dependencies are respected.

## **5. Why do we need two topological sorts?**

This is the most important concept in the problem.

Imagine:

```
Group A: [1, 2]
Group B: [3, 4]
```

Suppose the dependency is:

```
1 → 3
```

This means Group A must come before Group B.

Now suppose another dependency is:

```
4 → 2
```

This means Group B must come before Group A.

Together:

```
Group A → Group B
Group B → Group A
```

This creates a cycle.

There is no valid way to keep both groups together and satisfy both dependencies.

Therefore, we must return:

```
new int[0];
```

**Remember:** A valid item ordering alone is not enough. We also need a valid group ordering.

## **6. Complexity Analysis**

Let:

- `N` = number of items.
- `M` = number of groups after assigning unique groups.
- `E` = total number of dependencies.

| Operation               | Time complexity |
| ----------------------- | --------------- |
| Assign unique groups    | O(N)            |
| Build both graphs       | O(N + E)        |
| Topological sort groups | O(M + E)        |
| Topological sort items  | O(N + E)        |
| Combine results         | O(N)            |

**Overall Time Complexity**

# **O(N + M + E)**

**Space Complexity**

# **O(N + M + E)**

Both adjacency lists and the auxiliary structures require linear space in the number of nodes and edges.

## **7. Important interview takeaways**

Remember these concepts:

1. **Topological Sort:** Used when we have ordering constraints or dependencies.
2. **Kahn's Algorithm:** Uses indegree and a queue to generate a topological ordering.
3. **Cycle Detection:** If the number of processed nodes is smaller than the total nodes, a cycle exists.
4. **Graph of Graphs:** Sometimes one graph is not sufficient; here we need both item-level and group-level graphs.
5. **Unique Groups:** Every item with `group[i] == -1` must receive a separate group.

### **How to recognize this pattern in future problems**

Whenever you see:

- Tasks with prerequisites.
- Items that must stay together.
- Dependencies between different categories.
- Ordering constraints.

Think about **Topological Sorting + Grouping**.

**One important distinction:** In this solution, we sort the complete item graph and then distribute the sorted items into their respective groups. This works because the group-level topological sort guarantees that no cross-group dependency contradicts the group ordering.

**My suggestion:** Before moving to the next problem, make sure you can independently explain why we need two graphs and why assigning a unique group to every `-1` item is necessary. These are the two most important insights in LeetCode 1203.