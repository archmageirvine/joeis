package irvine.oeis.a402;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402212 Number of triangulations of a convex 3n-gon whose proper vertex 3-coloring is equitable, i.e., each of the three colors is used on exactly n vertices.
 * @author Sean A. Irvine
 */
public class A402212 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Binomial.binomial(2 * ++mN - 2, mN - 1).pow(3).multiply(3 * mN - 2).divide(mN * mN);
  }
}
