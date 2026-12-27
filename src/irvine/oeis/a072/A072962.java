package irvine.oeis.a072;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A072962 Unsigned reduced Euler characteristic for the matroid complex of cycle matroid for complete bipartite graph K_{n,n}.
 * @author Sean A. Irvine
 */
public class A072962 extends Sequence2 {

  private int mN = 1;

  // Distinguish the component of a fixed vertex in the first part.
  private final MemoryFunctionInt2<Z> mW = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int m) {
      if (n == 0) {
        return m == 0 ? Z.ONE : Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int i = 1; i <= n; ++i) {
        for (int j = 2; j <= m; ++j) {
          final Z weight = Z.valueOf(i).pow(j - 1).multiply(Z.valueOf(j).pow(i - 1)).multiply(j - 1);
          final Z choose = Binomial.binomial(n - 1, i - 1).multiply(Binomial.binomial(m, j));
          sum = sum.add(weight.multiply(choose).multiply(get(n - i, m - j)));
        }
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN - 2; ++k) {
      sum = sum.signedAdd((k & 1) == 0, Binomial.binomial(mN - 1, k).multiply(mW.get(mN - 1 - k, mN)));
    }
    return sum;
  }
}
