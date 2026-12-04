# Day 4: Perilous Pier

## Intuition

The printer repeats its $p$ instructions, so the barcode it prints has period $p$. The answer is the smallest $p$ for which the known colors at positions with the same remainder mod $p$ are all equal, since a `?` can be printed as any color.

## Approach

`minInstruction` tries each `windowLen` from 1 up. It takes the first `windowLen` characters as the pattern and walks the rest of the barcode in blocks of that length. A `?` in the pattern takes the first known color at its offset, and a known color that differs from the pattern rejects the length. Part 1 sums `minInstruction` over the lines, part 2 calls it once on the lines joined into one string.

## Complexity

- Time complexity:
  $O(n p)$ for a barcode of length $n$ that needs $p$ instructions, $O(n^2)$ at worst. Part 1 pays it for each line, part 2 once for the joined barcode.

- Space complexity:
  $O(p)$ for the pattern, plus $O(n)$ for the joined barcode in part 2.
