package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207176 Number of n X n 0..1 arrays avoiding 0 0 0 horizontally and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A207176 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207176() {
    super(1, Layout.SQUARE, 1, 4);
  }
}
