package irvine.oeis.a107;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A107699 Bisection (odd-indexed terms) of A107700.
 * @author Gregory Morse
 */
public class A107699 extends AffineSubsequence {

  /** Construct the sequence. */
  public A107699() {
    super(1, new A107700(), 2, -1);
  }
}
