# Lab 7 - Practice With HashMaps

## Objectives

To get practice with HashMaps.

## Setup

1. Create an eclipse java project with the same naming convention `pipelineid-lab7`.
1. Create a package `edu.sbcc.lab7`
1. Copy [Lab7.java](Lab7.java) into your package.
1. Copy [Lab7Tests.java](Lab7Tests.java) into your package.
1. Mouse over one of the `@Test` notation in Lab6Tests.java and select add Junit4...

## Assignment

1. Your task is find the frequency count of unigrams, bigrams, trigrams, and up to ngrams given by `n` in some text.
1. In our case all words are separated by spaces and you do not need to worry about punctuation.
1. Make all the tests pass.
1. Create a Main class with the public static void main method.
1. Instantiate an instance of your Lab7.
1. Download an interesting text file from the internet and pass the text in to your method.
1. Print out the returned HashMap and look at the results.
1. Try different values of n.

## Background

[Ngrams](http://en.wikipedia.org/wiki/N-gram) are the entry point for much of [Natural Language Processing](http://en.wikipedia.org/wiki/Natural_language_processing).

* A unigram is a single word.
* A bigram is two words.
* A trigram is three words.
* A ngram is n words.

## Hints

1. Start with getting your application work with just unigrams.
1. Next add in bigrams.
1. Finally, generalize your application to work with n.
1. You can use something like the following code to get your file in as a string (someFile.txt must be located at the root of your project):

  ```java
  List<String> lines = null;
  try {
    lines = Files.readAllLines(Paths.get("someFile.txt"));
  } catch (IOException e) {
    e.printStackTrace();
  }
  StringBuilder sb = new StringBuilder();
  for (String line : lines) {
    sb.append(line);
  }
  String text = sb.toString();
  ```

## Turn-in

1. Archive your project in eclipse and upload the whole project in Moodle.
