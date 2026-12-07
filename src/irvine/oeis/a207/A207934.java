package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207934 Number of n X n 0..1 arrays avoiding 0 0 1 and 1 0 0 horizontally and 0 0 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A207934 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207934() {
    super(1, Layout.SQUARE, 18, 66);
  }
}
