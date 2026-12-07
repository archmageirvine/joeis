package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207164 Number of n X n 0..1 arrays avoiding 0 0 0 and 1 0 1 horizontally and 0 0 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207164 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207164() {
    super(1, Layout.SQUARE, 33, 34);
  }
}
