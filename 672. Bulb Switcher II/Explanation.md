# 672. Bulb Switcher II

## Problem
All n bulbs start on. Four buttons flip all bulbs, even-labeled bulbs, odd-labeled bulbs, or bulbs labeled 3k + 1. Return the number of distinct configurations possible after exactly presses button presses.

## Key observations
Pressing the same button twice cancels its effect, and the order of presses does not matter. Only the parity of each button's press count matters. Also, the all-bulbs flip has the same effect as the even and odd flips together.

For n >= 3, the first three bulb states determine every later bulb. Bulb 3 reveals the odd-bulb flip, bulb 2 reveals the even-bulb flip, and the difference between bulbs 1 and 3 reveals the 3k + 1 flip. Thus there are at most 2^3 = 8 configurations.

## Cases
- 0 presses: only the initial configuration, so 1.
- n = 1 and presses > 0: either on or off, so 2.
- n = 2: one press gives 3 configurations; two or more give 4.
- n >= 3: one press gives 4 configurations, two give 7, and three or more give 8.

For n >= 3, two presses give the initial state (press a button twice) plus six distinct pairs. Three presses give all 8 states; four presses do too. Any larger count can add pairs of identical presses without changing a state.

## Complexity
Time: O(1). Space: O(1).

## Example
For n = 3 and presses = 1, the initial state is 111. Pressing the four buttons produces 000, 101, 010, and 011, respectively. All four are distinct, so the answer is 4.