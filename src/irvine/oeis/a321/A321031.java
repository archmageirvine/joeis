package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.oeis.BlockInsertionWords;
import irvine.oeis.LambdaSequence;

/**
 * A321031 Number of words of length 3n such that the index set of occurring letters is {1, 2, ..., k}, all letters are introduced in ascending order, and the words can be built by repeatedly inserting triples into the initially empty word.
 * @author Gregory Morse
 */
public class A321031 extends LambdaSequence {

  /** Construct the sequence. */
  public A321031() {
    super(0, n -> BlockInsertionWords.weighted(n, 3, Functions.BELL::z));
  }
}
