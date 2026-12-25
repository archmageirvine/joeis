package irvine.oeis.a333;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A333303 T(n, k) = [x^k] (-2)^n*(B(n, x/2) - B(n, (x+1)/2)) where B(n, x) are the Bernoulli polynomials. Triangle read by rows, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A333303 extends BaseTriangle {

  /** Construct the sequence. */
  public A333303() {
    super(0, 0, 0, n -> Math.max(1, n));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final Z t = BernoulliCoefficient.coefficient(n, k).multiply(Z.ONE.shiftLeft(n - k).subtract(1)).multiply(2).toZ();
    return (n & 1) == 0 ? t : t.negate();
  }
}
