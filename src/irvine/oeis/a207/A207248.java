package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207248 Number of n X n 0..1 arrays avoiding 0 0 1 and 1 0 1 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207248 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207248() {
    super(1, Layout.SQUARE, 34, 36);
  }
}
