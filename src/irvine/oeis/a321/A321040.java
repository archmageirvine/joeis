package irvine.oeis.a321;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.LambdaSequence;

/**
 * A321040 Number of words of length 3n such that all letters of the denary alphabet occur at least once and are introduced in ascending order and which can be built by repeatedly inserting triples of identical letters into the initially empty word.
 * @author Gregory Morse
 */
public class A321040 extends LambdaSequence {

  /** Construct the sequence. */
  public A321040() {
    super(10, n -> BlockInsertionWords.ascending(n, 10, 3));
  }
}
