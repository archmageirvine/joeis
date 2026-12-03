package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A206884 Number of n X n 0..1 arrays avoiding 0 1 0 horizontally and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A206884 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206884() {
    super(1, Layout.SQUARE, 4, 16);
  }
}
