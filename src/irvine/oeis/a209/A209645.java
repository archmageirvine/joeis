package irvine.oeis.a209;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A209645 Number of n X n 0..1 arrays avoiding 0 0 1 and 1 0 0 horizontally and 0 0 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A209645 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A209645() {
    super(1, Layout.SQUARE, 18, 34);
  }
}
