package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A206995 Number of n X n 0..1 arrays avoiding 0 1 0 horizontally and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A206995 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206995() {
    super(1, Layout.SQUARE, 4, 8);
  }
}
