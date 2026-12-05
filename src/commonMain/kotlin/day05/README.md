# Day 5: Rhythmic Factory

## Intuition
The value on the screen is the whole state, so the buttons make a graph over numbers, and breadth-first search finds the fewest presses for each of them. Part 1 asks for the numbers at most 3 presses away, and in Part 2 the limit of 4 digits leaves at most $10^4$ numbers, so the search can visit all of them.

## Approach
`String.push` reads the label of a button and returns the new value: `[A]` and `[A->B]` work on the decimal string, so `"$display$label"` gives A on a screen that shows 0, `[oct]` reads `toString(8)` as a decimal number, and `[bksp]` divides by 10. Part 1 calls kodvent's `bfs` from 0 with `maxDistance = 3`, which also ends the search although the numbers have no end, and sums the keys of the map. Part 2 calls `bfs` without a bound and drops every push that gives more than 4 digits, since such a press does nothing.

## Complexity
- Time complexity:
  $O(b^3)$ for Part 1 and $O(V b)$ for Part 2, for $b$ buttons and $V \le 10^4$ reachable values.

- Space complexity:
  $O(b^3)$ for Part 1 and $O(V + b)$ for Part 2.
