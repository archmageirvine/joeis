package irvine.oeis.a004;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A004111 Number of rooted identity trees with n nodes (rooted trees whose automorphism group is the identity group).
 * @author Sean A. Irvine
 */
public class A004111 extends Sequence0 {

  private static final class Trees extends EulerTransform {
    private Z term(final int n) {
      while (mN < n - 1) {
        next();
      }
      return n == 0 ? Z.ZERO : n == 1 ? Z.ONE : mBs.get(n - 1);
    }

    @Override
    protected Z advance() {
      // Replace each factor 1 + x^k by (1 - x^(2k))/(1 - x^k).
      return (mN & 1) == 0 ? term(mN).subtract(term(mN / 2)) : term(mN);
    }
  }

  private final Trees mTrees = new Trees();
  private int mN = -1;

  /**
   * Count rooted identity trees.
   * @param n number of nodes
   * @return number of trees
   */
  public Z a(final int n) {
    return mTrees.term(n);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
