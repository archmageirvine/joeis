package irvine.oeis.a118;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A118964 Triangle read by rows: T(n,k) is the number of Grand Dyck paths of semilength n that have k double rises above the x-axis (n &gt;= 1, k &gt;= 0).
 * @author Gregory Morse
 */
public class A118964 extends LambdaTable {

  private final MemoryFunctionInt2<Z> mNarayana = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int j, final int i) {
      return Binomial.binomial(j, i).multiply(Binomial.binomial(j, i - 1)).divide(j);
    }
  };

  private final MemoryFunctionInt2<Z> mPaths = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return k == 0 ? Z.ONE : Z.ZERO;
      }
      if (k >= n) {
        return Z.ZERO;
      }
      // Split off the first excursion. Negative excursions are unmarked.
      Z sum = get(n - 1, k).multiply2();
      for (int j = 1; j < n; ++j) {
        sum = sum.add(get(n - j - 1, k).multiply(Functions.CATALAN.z(j)));
        for (int i = 1; i <= Math.min(j, k); ++i) {
          sum = sum.add(get(n - j - 1, k - i).multiply(mNarayana.get(j, i)));
        }
      }
      return sum;
    }
  };

  /** Construct the sequence. */
  public A118964() {
    super(1, 1, n -> new Integer[] {0, n - 1}, null);
    mLambda = (n, k) -> mPaths.get(n, k);
  }
}
