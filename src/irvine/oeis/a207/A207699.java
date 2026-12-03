package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207699 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A207699 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207699() {
    super(1, Layout.SQUARE, 5, 66);
  }
}
