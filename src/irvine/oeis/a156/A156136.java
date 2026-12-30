package irvine.oeis.a156;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156136 A triangle of polynomial coefficients related to Mittag-Leffler polynomials: p(x,n)=Sum[Binomial[n, k]*Binomial[n - 1, n - k]*2^k*x^k, {k, 0, n}]/(2*x).
 * @author Gregory Morse
 */
public class A156136 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156136() {
    super(0, (n, k) -> Binomial.binomial(n + 1, k + 1).multiply(Binomial.binomial(n, k)).shiftLeft(k));
  }
}
