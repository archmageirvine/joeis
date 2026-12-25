package irvine.oeis.a225;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A225750 Triangle T(n,k) giving denominator of integral_{x=0..1} B(n,x)*B(k,x) dx, B = Bernoulli polynomial, n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A225750 extends BaseTriangle {

  /** Construct the sequence. */
  public A225750() {
    super(0, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return BernoulliCoefficient.innerProduct(n, k).den();
  }
}
