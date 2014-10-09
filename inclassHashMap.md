# In-class Exercise (Hash Maps - 20 Points)

Implement a method that takes a `String` as a parameter and returns a `HashMap<String,Integer>`.
The `HashMap` should should have each 1-gram found in the `String` as a key, and the value should be the number of times the word occurs in the String.
A 1-gram is a single word separated from other words by white space.
N-gram processing is a process used in Natural Language Processing, a fascinating area of Computer Science.

Your method should look like:

```java
public HashMap<String,Integer> count1Grams(String inputString) {
  HashMap<String,Integer> oneGramCounts = new HashMap<String,Integer>();

  // TODO your code goes here

  return oneGramCounts;
}
```

If I call your method with an input string like:

```java
  "Some random set of Words with repeating words"
```

The resulting HashMap should look like:

| Key       | Value |
|:----:     |:-----:|
| Some      | 1     |
| random    | 1     |
| set       | 1     |
| of        | 1     |
| words     | 2     |
| with      | 1     |
| repeating | 1     |

You can use `substring` and `indexOf` to extract the words from the `String` passed in.

You can use `HashMap` methods put and get to load up your `HashMap`.
