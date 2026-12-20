package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007378 a(n + 2), for n &gt;= 2, is smallest positive integer which is consistent with sequence being monotonically increasing and satisfying a(a(n + 2)) = 2n.
 * @author Sean A. Irvine
 */
public class A007378 extends CachedSequence {

  /** Construct the sequence. */
  public A007378() {
    super(2);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 2;
    switch (n) {
      case 0:
        return Z.THREE;
      case 1:
        return Z.FOUR;
      default:
        if ((n & 1) == 0) {
          return a(n / 2 + 1).multiply2();
        } else {
          return a(n / 2 + 2).add(a(n / 2 + 1));
        }
    }
  }
}
