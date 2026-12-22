package irvine.oeis.a321;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.LambdaSequence;

/**
 * A321033 Number of words of length 3n such that all letters of the ternary alphabet occur at least once and are introduced in ascending order and which can be built by repeatedly inserting triples into the initially empty word.
 * @author Gregory Morse
 */
public class A321033 extends LambdaSequence {

  /** Construct the sequence. */
  public A321033() {
    super(3, n -> BlockInsertionWords.ascending(n, 3, 3));
  }
}
