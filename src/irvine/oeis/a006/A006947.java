package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A006947 Number of two-rowed truncated monotone triangles of size n.
 * @author Sean A. Irvine
 */
public class A006947 extends Sequence1 {

  // After Doron Zeilberger, ROBBINS Maple package

  private int mN = 0;
  private Z[][] mPrefix;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    // Given a >= b, the preceding pair (i,j) satisfies
    // b <= i <= min(a,n-1), 1 <= j <= min(b,n-2).
    final Z[][] prefix = new Z[mN + 1][mN];
    for (int b = 0; b < mN; ++b) {
      prefix[0][b] = Z.ZERO;
    }
    for (int a = 1; a <= mN; ++a) {
      prefix[a][0] = Z.ZERO;
      Z sum = Z.ZERO;
      for (int b = 1; b < mN; ++b) {
        if (b <= a) {
          final int j = Math.min(b, mN - 2);
          final Z count = mN == 2 ? Z.ONE : mPrefix[Math.min(a, mN - 1)][j].subtract(mPrefix[b - 1][j]);
          sum = sum.add(count);
        }
        prefix[a][b] = prefix[a - 1][b].add(sum);
      }
    }
    mPrefix = prefix;
    return prefix[mN][mN - 1];
  }
}
