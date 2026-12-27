package irvine.oeis.a015;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A015159 Theta series of 17-dimensional lattice Q_17(6)^{+2}.
 * @author Gregory Morse
 */
public class A015159 extends AffineSubsequence {

  // In A015161, take successive cyclic shifts by 1 of
  // (0, 1, 0, 0, -1, 0, 0, 1, 0, -1, -1, 0, 0, 0, 0, -1, -1).
  // Their Gram matrix is 3 times the one here. Their span has index 3
  // and consists of vectors with coordinate sum divisible by 3.
  // Equivalently, the squared norm is divisible by 3.

  /** Construct the sequence. */
  public A015159() {
    super(0, new A015161(), 3, 0);
  }
}
