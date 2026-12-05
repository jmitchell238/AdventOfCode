**--- Day 5: Rhythmic Factory ---**

## Part 1

### Summary

A fancy microwave screen starts at `0`. Your puzzle input is its list of
buttons. Each button changes the number on the screen in its own way:

| Button | What it does | Example |
|---|---|---|
| `[A]` | append `A` (a `0` screen is replaced by `A`) | `0` -> `3` -> `33` |
| `[*A]` | multiply by `A` | `123` -> `1353` with `[*11]` |
| `[/A]` | divide by `A`, rounded down | `118` -> `16` with `[/7]` |
| `[A->B]` | replace every `A` digit with `B` | `101` -> `808` with `[1->8]` |
| `[oct]` | rewrite the number in octal (base 8) | `123` -> `173` |
| `[bksp]` | remove the last digit (one digit left -> `0`) | `26` -> `2` -> `0` |

Find every different number you can reach with **at most three** button
presses (zero presses counts, so `0` is always reachable) and add them up.
Each number only counts once, no matter how many ways you can reach it.

- With `[9] [*9] [/2] [1->9] [oct] [bksp]`, there are 22 reachable numbers
  and they add up to **4268**.

### Full text

You exit the mountain pass and turn the corner to arrive at some kind of large
manufacturing facility. Although the facility produces a vast assortment of
useful components, what you're here for today is multiple large tanks of magic
smoke.

The Elves don't need any help loading the magic smoke onto the train, so you
spend a few minutes exploring the interesting machines in the facility. In one
room, a group of Elves is struggling to operate what appears to be a normal
microwave.

As you approach, you discover that the Elves are just trying to figure out how
to input the appropriate cook time for their lunch. Once you're close enough to
read the button labels, you immediately realize the problem: this isn't actually
a normal microwave at all. It's a fancy microwave.

Fancy microwaves are similar to normal microwaves. They have a screen which can
display digits, and they have buttons that let you input the cook time. However,
one important difference is that fancy microwaves have unusual buttons (for
optimized product experience ergonomics, apparently).

The screen initially displays the value `0`. The available buttons (your puzzle
input) might be any of the following, where `A` and `B` are placeholders for
numbers:

- `[A]`: When pressed, appends `A` to the displayed value. (If the displayed
  value was `0`, it is replaced with `A` instead.) So, if the screen currently
  shows `0`, pushing `[3]` once would change the value to `3`, and pushing it a
  second time would change the value to `33`.
- `[*A]`: When pressed, multiplies the displayed value by `A`. If the screen
  currently shows `0`, pushing `[*11]` once would leave the value as `0`; if the
  screen currently shows `123`, pushing `[*11]` would change the value to
  `1353`.
- `[/A]`: When pressed, divides the displayed value by `A`, rounded down. If the
  screen currently shows `118`, pushing `[/7]` would change the value to `16`;
  pushing `[/7]` again would change the value to `2`.
- `[A->B]`: When pressed, replaces all instances of `A` in the displayed value
  with `B`. If the screen currently shows `101`, pushing `[1->8]` would change
  the value to `808`. If the screen currently shows `0`, pushing `[0->8]` would
  change the value to `8`.
- `[oct]`: When pressed, replaces the displayed value with the digits of its
  octal representation. If the screen currently shows `123`, pushing `[oct]`
  would change the value to `173`; pushing `[oct]` a second time would change
  the value to `255`.
- `[bksp]`: When pressed, removes the rightmost digit of the displayed value.
  (If the displayed value only had one digit, the value becomes `0` instead.) If
  the screen currently shows `26`, pushing `[bksp]` would change the value to
  `2`; pushing `[bksp]` a second time would change the value to `0`, and pushing
  `[bksp]` again would leave the value as `0`.

Rather than call you every time they want to cook something in the microwave,
the Elves would like to know every number that they can reach with at most three
button presses (starting from the screen displaying `0`).

For example, suppose the fancy microwave had these buttons:

```
[9] [*9] [/2] [1->9] [oct] [bksp]
```

Starting from `0`, you could obtain the following numbers with at most three
button presses (where each number is followed by an example method to obtain
it):

```
0: (no buttons pushed)
1: [9][oct][bksp]
2: [9][/2][/2]
4: [9][/2]
5: [9][oct][/2]
8: [9][*9][bksp]
9: [9]
11: [9][oct]
13: [9][oct][oct]
36: [9][/2][*9]
40: [9][*9][/2]
49: [9][9][/2]
81: [9][*9]
89: [9][*9][1->9]
99: [9][9]
119: [9][oct][9]
121: [9][*9][oct]
143: [9][9][oct]
729: [9][*9][*9]
819: [9][*9][9]
891: [9][9][*9]
999: [9][9][9]
```

The sum of all of these numbers (counting each distinct number only once) is
`4268`.

Considering just the buttons on the Elves' fancy microwave, what is the sum of
every number reachable in at most three button presses?

---

## Part 2

### Summary

Same buttons, but now there's **no limit** on how many presses. The catch: the
screen only shows **at most four digits**. Any press that would make the number
bigger than four digits (over `9999`) does nothing, and the screen stays the
same. Find every different number you can ever reach and add them up.

- `4096` with `[*2]` -> `8192`; pressing `[*2]` again does nothing (`16384` is five digits).
- The example buttons `[9] [*9] [/2] [1->9] [oct] [bksp]` give **35332647**.

Your Part 1 answer was **17676**.

### Full text

Sometimes, when their code is compiling, the Elves have time for more than three
button presses. They'd like to know every number they can make using the
buttons on the fancy microwave.

Of course, even fancy microwaves have limits, regardless of what the fancy
salespeople want you to believe. In this case, the fancy microwave's screen can
only display at most four digits. As a safety feature, if a button would cause
the value displayed by the screen to exceed four digits, that button instead
does nothing.

So, if the displayed value were `4096`, pushing `[*2]` would change the value to
`8192`. However, pushing `[*2]` while the screen shows `8192` would have no
effect, leaving the displayed value as `8192`.

Consider the above example again. Starting from `0`, you could obtain many
different numbers with any number of button presses. The sum of every distinct
number you could obtain is `35332647`.

What is the sum of every number reachable in any number of button presses?
