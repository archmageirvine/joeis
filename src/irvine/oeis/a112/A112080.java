package irvine.oeis.a112;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A112080 a(n) = difference between Jacobi-first-non-one(24n+1) and Jacobi-first-non-one(24n-1).
 * @author Gregory Morse
 */
public class A112080 extends AffineSubsequence {

  /** Construct the sequence. */
  public A112080() {
    super(1, new A112053(), 6, 0);
  }
}
