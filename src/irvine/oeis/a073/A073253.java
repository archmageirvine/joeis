package irvine.oeis.a073;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A073253 Table of expansion of Product (1+(xy)^n/y)(1+(xy)^n/x), n&gt;0 by antidiagonals.
 * @author Sean A. Irvine
 */
public class A073253 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;

  private Z t(final int n, final int m) {
    // By the Jacobi triple product with q = xy, a fixed difference d
    // contributes x^(d(d+1)/2) y^(d(d-1)/2) times the partition series in q.
    final long d = Math.abs(n - m);
    final long k = Math.min(n, m) - d * (d - 1) / 2;
    return k < 0 ? Z.ZERO : Functions.PARTITIONS.z(k);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM, mN - mM);
  }
}

