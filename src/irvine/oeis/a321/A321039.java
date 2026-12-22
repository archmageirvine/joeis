package irvine.oeis.a321;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.LambdaSequence;

/**
 * A321039 Number of words of length 3n such that all letters of the nonary alphabet occur at least once and are introduced in ascending order and which can be built by repeatedly inserting triples of identical letters into the initially empty word.
 * @author Gregory Morse
 */
public class A321039 extends LambdaSequence {

  /** Construct the sequence. */
  public A321039() {
    super(9, n -> BlockInsertionWords.ascending(n, 9, 3));
  }
}
