package irvine.oeis.a283;

import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.a054.A054973;

/**
 * A283486 Number of k such that sigma(k) = 2n where sigma(m) = A000203(m) is the sum of the divisors of m.
 * @author Gregory Morse
 */
public class A283486 extends AffineSubsequence {

  /** Construct the sequence. */
  public A283486() {
    super(1, new A054973(), 2, 0);
  }
}
