package irvine.oeis.a216;

import irvine.math.MemoryFunction2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A216242 Triangular array read by rows: T(n,k) is the number of functions f:{1,2,...,n}-&gt;{1,2,...,n} with a height of k; n&gt;=1, 0&lt;=k&lt;=n-1.
 * @author Gregory Morse
 */
public class A216242 extends Triangle {

  /** Construct the sequence. */
  public A216242() {
    setOffset(1);
  }

  // Labelled trees of height at most h: T_h = x exp(T_{h-1}).
  private final MemoryFunction2<Integer, Z> mTrees = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer h) {
      if (n == 1) {
        return Z.ONE;
      }
      if (h == 0) {
        return Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j < n; ++j) {
        sum = sum.add(Binomial.binomial(n, j).multiply(j).multiply(get(j, h - 1)).multiply(get(n - j, h)));
      }
      return sum.divide(n - 1);
    }
  };

  // Labelled mappings of height at most h have e.g.f. 1/(1-T_h).
  private final MemoryFunction2<Integer, Z> mMaps = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer h) {
      if (n == 0) {
        return Z.ONE;
      }
      if (h < 0) {
        return Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        sum = sum.add(Binomial.binomial(n, j).multiply(mTrees.get(j, h)).multiply(get(n - j, h)));
      }
      return sum;
    }
  };

  @Override
  protected Z compute(final int n, final int k) {
    return mMaps.get(n + 1, k).subtract(mMaps.get(n + 1, k - 1));
  }
}
