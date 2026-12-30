package irvine.oeis.a034;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;

/**
 * A034328 Triangle read by rows: T(n,k) = number of loopless, regular k X n-matrix matroids of dimension k (or n-matroids of rank k).
 * @author Gregory Morse
 */
public class A034328 extends A034327 {

  // Bivariate Euler transform: a loopless matroid is a multiset of
  // connected components, with size and rank both additive.
  private final MemoryFunctionInt2<Z> mAll = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return k == 0 ? Z.ONE : Z.ZERO;
      }
      if (k < 1 || k > n) {
        return Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int i = 1; i <= n; ++i) {
        for (int j = Math.max(1, k - n + i); j <= Math.min(k, i); ++j) {
          final Z weight = connected(i, j).multiply(i);
          for (int s = n - i, r = k - j; s >= 0 && r >= 0; s -= i, r -= j) {
            sum = sum.add(weight.multiply(get(s, r)));
          }
        }
      }
      return sum.divide(n);
    }
  };

  protected A034328(final int column) {
    super(column);
  }

  /** Construct the sequence. */
  public A034328() {
    this(0);
  }

  @Override
  protected int width(final int n) {
    return n;
  }

  @Override
  protected Z count(final int n, final int k) {
    return mAll.get(n, k);
  }
}
