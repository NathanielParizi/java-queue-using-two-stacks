# Queue using two stacks in Java

A queue removes the oldest item first. Push new items onto the incoming stack. To peek or dequeue, read the top of the outgoing stack. If that stack is empty, transfer all incoming items onto it first. This reverses their order and puts the oldest item on top.

For example, enqueue 10 and 20, then peek. The transfer puts 10 on top of 20. Enqueuing 30 leaves it on the incoming stack while 10 and 20 depart in order. Transferring only when the outgoing stack is empty prevents newer arrivals from overtaking older ones.

## Big O complexity

| Operation | Worst-case time | Amortized time |
| --- | --- | --- |
| enqueue | O(1) | O(1) |
| dequeue or peek | O(n) | O(1) |
| isEmpty | O(1) | O(1) |

Here n is the number of queued elements. Each item crosses stacks at most once, so the total transfer work over a sequence of operations is linear in the number of enqueues. The linked stacks use O(n) total storage. Calling dequeue or peek on an empty queue throws NoSuchElementException.

## Run

```sh
javac QueueUsingTwoStacks.java
java QueueUsingTwoStacks
```

Expected output

```text
10
10
20
30
true
```
