package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A206988 Number of n X n 0..1 arrays avoiding 0 0 0 horizontally and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A206988 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206988() {
    super(1, Layout.SQUARE, 1, 128);
  }
}
