package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A206930 Number of n X n 0..1 arrays avoiding 0 0 0 horizontally and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A206930 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206930() {
    super(1, Layout.SQUARE, 1, 8);
  }
}
