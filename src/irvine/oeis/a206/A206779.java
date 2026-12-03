package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A206779 Number of n X n 0..1 arrays avoiding 0 0 1 horizontally and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A206779 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206779() {
    super(1, Layout.SQUARE, 2, 8);
  }
}
