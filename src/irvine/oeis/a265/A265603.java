package irvine.oeis.a265;

import irvine.math.polynomial.BernoulliTransforms;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A265603 Triangle read by rows, the denominators of the Bell transform of B(2n,1) where B(n,x) are the Bernoulli polynomials.
 * @author Gregory Morse
 */
public class A265603 extends Triangle {

  private final BernoulliTransforms mTable = new BernoulliTransforms(2);

  @Override
  protected Z compute(final int n, final int k) {
    return mTable.bell(n, k).den();
  }
}
