package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207736 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207736 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207736() {
    super(1, Layout.SQUARE, 5, 18);
  }
}
