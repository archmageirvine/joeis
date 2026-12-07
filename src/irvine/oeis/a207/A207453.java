package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207453 T(n,k) = Number of n X k 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 0 1 and 1 0 1 vertically.
 * vertically.
 * @author Gregory Morse
 */
public class A207453 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207453() {
    super(1, Layout.ANTIDIAGONAL, 3, 34);
  }
}
