package irvine.oeis.a162;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A162299 Faulhaber's triangle: triangle T(k,y) read by rows, giving denominator of the coefficient [m^y] of the polynomial Sum_{x=1..m} x^(k-1).
 * @author Gregory Morse
 */
public class A162299 extends BaseTriangle {

  /** Construct the sequence. */
  public A162299() {
    super(0, 0, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return BernoulliCoefficient.powerSum(n, k).den();
  }
}
