package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207902 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 0 and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A207902 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207902() {
    super(1, Layout.SQUARE, 5, 9);
  }
}
