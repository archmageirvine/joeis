package irvine.oeis.a321;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.LambdaSequence;

/**
 * A321036 Number of words of length 3n such that all letters of the senary alphabet occur at least once and are introduced in ascending order and which can be built by repeatedly inserting triples of identical letters into the initially empty word.
 * @author Gregory Morse
 */
public class A321036 extends LambdaSequence {

  /** Construct the sequence. */
  public A321036() {
    super(6, n -> BlockInsertionWords.ascending(n, 6, 3));
  }
}
