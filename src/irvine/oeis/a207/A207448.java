package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207448 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 0 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207448 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207448() {
    super(1, Layout.SQUARE, 3, 34);
  }
}
