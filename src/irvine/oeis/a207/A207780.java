package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207780 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 1 horizontally and 0 0 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207780 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207780() {
    super(1, Layout.SQUARE, 9, 33);
  }
}
