package irvine.oeis.a220;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A220963 Faulhaber's triangle: triangle of denominators of coefficients of power-sum polynomials.
 * @author Gregory Morse
 */
public class A220963 extends BaseTriangle {

  /** Construct the sequence. */
  public A220963() {
    super(0, 0, 0, n -> n + 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return BernoulliCoefficient.powerSum(n, k).den();
  }
}
