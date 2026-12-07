package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208102 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 1 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A208102 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208102() {
    super(1, Layout.SQUARE, 5, 72);
  }
}
