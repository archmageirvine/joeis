package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207435 Number of n X n 0..1 arrays avoiding 0 0 1 and 0 1 0 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207435 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207435() {
    super(1, Layout.SQUARE, 6, 18);
  }
}
