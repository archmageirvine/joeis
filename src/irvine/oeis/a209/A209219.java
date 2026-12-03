package irvine.oeis.a209;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A209219 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 1 0 and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A209219 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A209219() {
    super(1, Layout.SQUARE, 5, 132);
  }
}
