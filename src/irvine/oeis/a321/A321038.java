package irvine.oeis.a321;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.LambdaSequence;

/**
 * A321038 Number of words of length 3n such that all letters of the octonary alphabet occur at least once and are introduced in ascending order and which can be built by repeatedly inserting triples of identical letters into the initially empty word.
 * @author Gregory Morse
 */
public class A321038 extends LambdaSequence {

  /** Construct the sequence. */
  public A321038() {
    super(8, n -> BlockInsertionWords.ascending(n, 8, 3));
  }
}
