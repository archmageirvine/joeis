package irvine.oeis.a015;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A015164 Theta series of 17-dimensional lattice Q'_17(6)^{+3}.
 * @author Gregory Morse
 */
public class A015164 extends AffineSubsequence {

  // In A015165, take successive cyclic shifts by 3 of
  // (1, 1, 0, -1, -1, 0, 1, 1, 0, -1, -1, 0, 1, 1, -1, -2, -1).
  // Their Gram matrix is 1 times the one here. Their span has index 2
  // and consists of vectors with coordinate sum divisible by 2.
  // Equivalently, the squared norm is divisible by 2.

  /** Construct the sequence. */
  public A015164() {
    super(0, new A015165(), 2, 0);
  }
}
