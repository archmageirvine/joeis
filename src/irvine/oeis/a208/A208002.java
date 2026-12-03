package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208002 Number of n X n 0..1 arrays avoiding 0 0 1 and 1 0 0 horizontally and 0 1 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A208002 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208002() {
    super(1, Layout.SQUARE, 18, 72);
  }
}
