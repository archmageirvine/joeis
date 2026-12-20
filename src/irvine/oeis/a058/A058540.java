package irvine.oeis.a058;

import irvine.math.z.Z;

/**
 * A058540 Another 3-way generalization of series-parallel networks with n unlabeled edges.
 * @author Sean A. Irvine
 */
public class A058540 extends A058371 {

  @Override
  public Z next() {
    final Z s = super.next();
    return mN == 1 ? Z.ONE : s.multiply(3);
  }
}
