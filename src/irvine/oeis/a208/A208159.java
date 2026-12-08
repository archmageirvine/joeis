package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A208159 Number of n X n 0..1 arrays avoiding 0 0 0 and 1 0 1 horizontally and 0 0 1 and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A208159 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208159() {
    super(1, Layout.SQUARE, 33, 6);
  }
}
