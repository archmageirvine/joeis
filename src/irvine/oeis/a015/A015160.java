package irvine.oeis.a015;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A015160 Theta series of 17-dimensional lattice Q_17(6)^{+3}.
 * @author Gregory Morse
 */
public class A015160 extends AffineSubsequence {

  // In A015161, take successive cyclic shifts by 1 of
  // (1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0).
  // Their Gram matrix is 2 times the one here. Their span has index 2
  // and consists of vectors with coordinate sum divisible by 2.
  // Equivalently, the squared norm is divisible by 4.

  /** Construct the sequence. */
  public A015160() {
    super(0, new A015161(), 4, 0);
  }
}
