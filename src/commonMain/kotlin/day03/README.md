# Day 3: Foggy Forest

## Intuition

A square is fixed by one corner and the side that leaves it, since the side turned by 90 degrees gives the other 2 corners. Going around a square gives 4 sides, each the previous one turned, and exactly one of them has $x > 0$ and $y \ge 0$, so each square is counted once.

## Approach

`squareSides` takes the trees with kodvent's `positionsOf('#')` and, for every tree `a`, tries the side from `a` to every tree. It keeps the side if it lies in that quadrant and `getOrNull` finds trees at `a + next` and `a + side + next`, where `next` is `side.turnRight()`. Part 2 is the number of kept sides, part 1 counts those with `y == 0`, since a grid-aligned square keeps its top side and a rotated square has no horizontal side.

## Complexity

- Time complexity:
  $O(n + t^2)$ for $n$ cells and $t$ trees, the same for both parts.

- Space complexity:
  $O(t + s)$ for $s$ squares.
