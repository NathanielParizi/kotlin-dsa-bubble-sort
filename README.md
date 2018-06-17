# Bubble Sort in Kotlin

Swap adjacent inversions until a pass makes no swaps. Each completed pass puts the largest remaining value in its final position.

## Big O complexity

Best O(n), average and worst O(n²) time. O(1) auxiliary space.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
[-2, 0, 4, 4, 5]
```
