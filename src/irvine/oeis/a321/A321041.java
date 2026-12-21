package irvine.oeis.a321;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.LambdaSequence;

/**
 * A321041 Number of words of length 6n such that all letters of the n-ary alphabet occur at least once and are introduced in ascending order and which can be built by repeatedly inserting triples of identical letters into the initially empty word.
 * @author Gregory Morse
 */
public class A321041 extends LambdaSequence {

  /** Construct the sequence. */
  public A321041() {
    super(0, n -> BlockInsertionWords.ascending(Math.multiplyExact(2, n), n, 3));
  }
}
