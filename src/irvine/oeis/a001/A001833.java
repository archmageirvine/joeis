package irvine.oeis.a001;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A001833 Number of labeled graded partially ordered sets with n elements.
 * @author Sean A. Irvine
 */
public class A001833 extends Sequence0 {

  private int mN = -1;

  // Klarner's Eq. 4 (A001827), grouping the compositions by last part k.
  private final MemoryFunctionInt2<Z[]> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z[] compute(final int h, final int n) {
      final Z[] counts = new Z[n + 1];
      for (int k = 0; k <= n; ++k) {
        if (h == 1) {
          counts[k] = k == n ? Z.ONE : Z.ZERO;
        } else {
          final Z[] prev = get(h - 1, n - k);
          Z sum = Z.ZERO;
          for (int j = 0; j < prev.length; ++j) {
            sum = sum.add(prev[j].shiftLeft((long) j * k));
          }
          counts[k] = sum.multiply(Binomial.binomial(n, k));
        }
      }
      return counts;
    }
  };

  // Eq. 7 in Klarner: C_h = B_h C_{h-1}. Appending a final part
  // of size zero recovers the total for one fewer level.
  Z b(final int h, final int n) {
    if (h <= 1 || n <= 1) {
      return Z.ONE;
    }
    final Z[] b = new Z[n + 1];
    for (int i = 0; i <= n; ++i) {
      Z t = mCounts.get(h + 1, i)[0];
      for (int j = 0; j < i; ++j) {
        t = t.subtract(Binomial.binomial(i, j).multiply(b[j]).multiply(mCounts.get(h, i - j)[0]));
      }
      b[i] = t;
    }
    return b[n];
  }

  @Override
  public Z next() {
    ++mN;
    return b(mN, mN);
  }
}
