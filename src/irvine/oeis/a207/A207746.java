package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207746 Number of n X n 0..1 arrays avoiding 0 0 1 and 0 1 1 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207746 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207746() {
    super(1, Layout.SQUARE, 10, 18);
  }
}
