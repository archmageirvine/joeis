package irvine.oeis.a043;

import java.util.ArrayList;

import irvine.math.MemoryFunction2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002190;

/**
 * A043546 Coefficients of asymptotic expansion of return probability for random walk in d-dimensional cubic lattice as a function of d.
 * @author Sean A. Irvine
 */
public class A043546 extends Sequence0 {

  private final A002190 mSource = new A002190();
  private final ArrayList<Z> mLog = new ArrayList<>();
  private final ArrayList<Z> mG = new ArrayList<>();
  private final ArrayList<Z> mReturn = new ArrayList<>();

  // (2k)! times [x^k y^w] exp(log(I_0(2*y*sqrt(x)))/(2*y)).
  private final MemoryFunction2<Integer, Z> mCounts = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer k, final Integer w) {
      if (k == 0) {
        return w == 0 ? Z.ONE : Z.ZERO;
      }
      if (w < k || w >= 2 * k) {
        return Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        final Z prev = get(k - j, w - 2 * j + 1);
        if (!prev.isZero()) {
          final Z t = Binomial.binomial(2L * k, 2L * j).multiply(mLog.get(j)).multiply(prev);
          sum = sum.signedAdd((j & 1) == 1, t);
        }
      }
      return sum.divide(2L * k);
    }
  };

  @Override
  public Z next() {
    final int n = mG.size();
    mLog.add(mSource.next().multiply(n).multiply(Binomial.binomial(2L * n, n)));
    Z g = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      g = g.add(mCounts.get(k, n));
    }
    mG.add(g);
    // Return probabilities have generating function 1 - 1/G.
    Z res = n == 0 ? Z.ZERO : g;
    for (int j = 1; j < n; ++j) {
      res = res.subtract(mG.get(j).multiply(mReturn.get(n - j)));
    }
    mReturn.add(res);
    return res;
  }
}
