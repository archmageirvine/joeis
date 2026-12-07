package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208063 Number of n X n 0..1 arrays avoiding 0 0 0 and 1 1 1 horizontally and 0 0 1 and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A208063 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208063() {
    super(1, Layout.SQUARE, 129, 10);
  }
}
