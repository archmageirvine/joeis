package irvine.oeis.a015;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A015162 Theta series of 17-dimensional lattice Q'_17(6).
 * @author Gregory Morse
 */
public class A015162 extends AffineSubsequence {

  // In A015165, take successive cyclic shifts by 5 of
  // (0, 2, 1, -1, -2, -1, 1, 2, 0, -2, -2, -1, 1, 1, -1, -2, -2).
  // Their Gram matrix is 3 times the one here. Their span has index 6
  // and consists of vectors with coordinate sum divisible by 6.
  // Equivalently, the squared norm is divisible by 6.

  /** Construct the sequence. */
  public A015162() {
    super(0, new A015165(), 6, 0);
  }
}
