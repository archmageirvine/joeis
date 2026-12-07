package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207019 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 1 horizontally and 0 0 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207019 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207019() {
    super(1, Layout.SQUARE, 9, 34);
  }
}
