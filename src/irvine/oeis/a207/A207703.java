package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207703 T(n,k) = Number of n X k 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 1 1 0 vertically.
 * vertically.
 * @author Gregory Morse
 */
public class A207703 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207703() {
    super(1, Layout.ANTIDIAGONAL, 5, 66);
  }
}
