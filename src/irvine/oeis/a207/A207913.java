package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207913 Number of n X n 0..1 arrays avoiding 0 0 0 and 1 0 1 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207913 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207913() {
    super(1, Layout.SQUARE, 33, 36);
  }
}
