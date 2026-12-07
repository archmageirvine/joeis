package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208073 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 0 0 and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A208073 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208073() {
    super(1, Layout.SQUARE, 3, 5);
  }
}
