package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207082 Number of n X n 0..1 arrays avoiding 0 0 0 horizontally and 0 0 1 vertically.
 * @author Gregory Morse
 */
public class A207082 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207082() {
    super(1, Layout.SQUARE, 1, 2);
  }
}
