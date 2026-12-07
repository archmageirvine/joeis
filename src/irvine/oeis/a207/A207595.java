package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207595 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207595 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207595() {
    super(1, Layout.SQUARE, 5, 34);
  }
}
