package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A206877 Number of n X n 0..1 arrays avoiding 0 1 0 horizontally and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A206877 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206877() {
    super(1, Layout.SQUARE, 4, 32);
  }
}
