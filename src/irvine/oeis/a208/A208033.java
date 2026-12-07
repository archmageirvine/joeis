package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208033 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208033 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208033() {
    super(1, Layout.SQUARE, 5, 33);
  }
}
