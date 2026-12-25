package irvine.oeis.a220;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A220962 Faulhaber's triangle: triangle of numerators of coefficients of power-sum polynomials.
 * @author Gregory Morse
 */
public class A220962 extends BaseTriangle {

  /** Construct the sequence. */
  public A220962() {
    super(0, 0, 0, n -> n + 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return BernoulliCoefficient.powerSum(n, k).num();
  }
}
