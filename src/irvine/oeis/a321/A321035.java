package irvine.oeis.a321;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.LambdaSequence;

/**
 * A321035 Number of words of length 3n such that all letters of the quinary alphabet occur at least once and are introduced in ascending order and which can be built by repeatedly inserting triples of identical letters into the initially empty word.
 * @author Gregory Morse
 */
public class A321035 extends LambdaSequence {

  /** Construct the sequence. */
  public A321035() {
    super(5, n -> BlockInsertionWords.ascending(n, 5, 3));
  }
}
