package irvine.oeis.a015;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A015158 Theta series of 17-dimensional lattice Q_17(6).
 * @author Gregory Morse
 */
public class A015158 extends AffineSubsequence {

  // In A015161, take successive cyclic shifts by 1 of
  // (0, 0, 1, 0, 0, 0, 1, 0, 0, -1, -1, -1, -1, -1, -1, -1, -1).
  // Their Gram matrix is 6 times the one here. Their span has index 6
  // and consists of vectors with coordinate sum divisible by 6.
  // Equivalently, the squared norm is divisible by 12.

  /** Construct the sequence. */
  public A015158() {
    super(0, new A015161(), 12, 0);
  }
}
