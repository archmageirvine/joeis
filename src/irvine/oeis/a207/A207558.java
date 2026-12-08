package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207558 Number of n X n 0..1 arrays avoiding 0 0 1 and 0 1 0 horizontally and 0 1 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A207558 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207558() {
    super(1, Layout.SQUARE, 6, 72);
  }
}
