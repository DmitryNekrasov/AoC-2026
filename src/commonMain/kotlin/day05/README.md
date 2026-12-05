# Day 5: Rhythmic Factory

## Intuition
With a limit of 3 presses, a value that is seen again with fewer presses can still lead to new numbers, so Part 1 cannot skip seen values and tries all $1 + b + b^2 + b^3$ sequences for $b$ buttons. Without the limit, the state is only the displayed value, and with at most 4 digits there are $10^4$ of them, so Part 2 expands each value once.

## Approach
Each button is a class of the sealed interface `Button` with a `push` method that returns the new value. For example, `Number` computes `display * 10 + value`, which gives `value` when the screen shows 0, and `Oct` reads `display.toString(8)` as a decimal number. Part 1 runs `backtrack` over all sequences of at most 3 presses and sums `results`, the set of values it sees. Part 2 has a copy of `backtrack` without the press limit, which skips a push that gives more than 4 digits or a value already in `results`.

## Complexity
- Time complexity:
  $O(b^3)$ for Part 1 and $O(V b)$ for Part 2, for $b$ buttons and $V \le 10^4$ reachable values.

- Space complexity:
  $O(b^3)$ for Part 1. $O(V b)$ for Part 2, because in the worst case every value on the current path keeps up to $b$ calls of `backtrack` on the stack.
