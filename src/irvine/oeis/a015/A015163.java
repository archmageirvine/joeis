package irvine.oeis.a015;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A015163 Theta series of 17-dimensional lattice Q'_17(6)^{+2}.
 * @author Gregory Morse
 */
public class A015163 extends AffineSubsequence {

  // In A015165, take successive cyclic shifts by 3 of
  // (0, 2, 1, -1, -2, -1, 1, 1, 1, -1, -2, -1, 1, 2, 0, -2, -2).
  // Their Gram matrix is 3 times the one here. Their span has index 3
  // and consists of vectors with coordinate sum divisible by 3.
  // Equivalently, the squared norm is divisible by 3.

  /** Construct the sequence. */
  public A015163() {
    super(0, new A015165(), 3, 0);
  }
}
