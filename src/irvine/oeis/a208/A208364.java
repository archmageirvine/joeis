package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A208364 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 0 1 and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A208364 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208364() {
    super(1, Layout.SQUARE, 3, 6);
  }
}
