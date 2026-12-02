# Day 1: Dusty Shed

## Intuition
A top-k-frequent problem: both parts read the same frequency ranking, part one from the top and part two from the bottom.

## Approach
Count each ID with kodvent's `counts()` and pick the entries by count with `kLargestBy` and `kSmallestBy`, without sorting all of them. The product of the keys in `kLargestBy(3)` answers part one, and in `kSmallestBy(3)` part two.

## Complexity
- Time complexity: $O(n + m \log k)$ for $n$ IDs, $m$ of them distinct, and $k = 3$.

- Space complexity: $O(m)$