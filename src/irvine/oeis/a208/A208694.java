package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A208694 Number of n X n 0..1 arrays avoiding 0 0 1 and 1 0 0 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208694 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208694() {
    super(1, Layout.SQUARE, 18, 36);
  }
}
