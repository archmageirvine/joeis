package irvine.oeis.a341;

import irvine.oeis.a061.A061026;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A341845 a(n) = A061026(2n): smallest k such that 2n divides phi(k), phi = A000010.
 * @author Gregory Morse
 */
public class A341845 extends AffineSubsequence {

  /** Construct the sequence. */
  public A341845() {
    super(1, new A061026(), 2, 0);
  }
}
