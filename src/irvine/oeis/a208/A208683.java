package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208683 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 1 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208683 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208683() {
    super(1, Layout.SQUARE, 3, 40);
  }
}
