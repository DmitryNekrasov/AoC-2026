# Day 1: Dusty Shed

## Intuition
A top-k-frequent problem: both parts read the same frequency ranking, part one from the top and part two from the bottom.

## Approach
Count each ID in a `HashMap` with kodvent's `increment` and sort the entries by count once. The product of the keys in `takeLast(3)` answers part one, and in `take(3)` part two.

## Complexity
- Time complexity: $O(n + m \log m)$ for $n$ IDs, $m$ of them distinct.

- Space complexity: $O(m)$