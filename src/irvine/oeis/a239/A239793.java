package irvine.oeis.a239;

import irvine.math.polynomial.BernoulliTransforms;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A239793 Denominator of b_{2n}(1/4), where b_{n}(x) are N\u00f8rlund's generalized Bernoulli polynomials.
 * @author Gregory Morse
 */
public class A239793 extends Sequence0 {

  private final BernoulliTransforms mTable = new BernoulliTransforms(1);

  private int mN = -1;

  @Override
  public Z next() {
    return mTable.quarter(++mN).den();
  }
}
