# Day 2: Fulminating Farmland

## Intuition

The waypoints are periodic, so a move's length depends only on the pair of colors: it is the forward distance on a ring of six, from 1 up to 6 for the same color. In Part 2 the greedy always prefers the current color and then the colors behind it on the ring, so starting from red it consumes them in the fixed order `r, v, b, g, y, o`. The rearrangement is just a sort.

## Approach

Part 1 precomputes all 36 pair distances from the doubled pattern `roygbvroygbv`, prepends `r` as the starting position, and sums the lookups over adjacent pairs. Part 2 sorts the program by rank in `r, v, b, g, y, o` and reuses Part 1.

## Complexity

- Time complexity:
  $O(n)$ for Part 1, $O(n \log n)$ for Part 2.

- Space complexity:
  $O(n)$