package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207117 Number of n X n 0..1 arrays avoiding 0 0 1 and 0 1 0 horizontally and 0 0 1 and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A207117 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207117() {
    super(1, Layout.SQUARE, 6, 10);
  }
}
