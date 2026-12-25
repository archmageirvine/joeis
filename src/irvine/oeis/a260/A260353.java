package irvine.oeis.a260;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A260353 Number of unlabeled rooted trees with n nodes where the outdegrees (branching factors) of adjacent nodes differ by at least one.
 * @author Gregory Morse
 */
public class A260353 extends Sequence0 {
  private final List<Z> mTotals = new ArrayList<>();
  private final List<Z[]> mDegrees = new ArrayList<>();
  private final MemoryFunctionInt2<Z> mMultisets = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      if (n == k) {
        return Z.ONE;
      }
      Z total = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        for (int s = 1; s <= (n - k + j) / j; ++s) {
          total = total.add(mTotals.get(s).multiply(get(n - j * s, k - j)));
        }
      }
      return total.divide(k);
    }
  };
  private final MemoryFunctionInt3<Z> mExclusions = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int degree) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        for (int s = degree + 1; s <= (n - (k - j) * (degree + 1)) / j; ++s) {
          final Z count = mDegrees.get(s)[degree];
          if (!count.isZero()) {
            total = total.add(count.multiply(get(n - j * s, k - j, degree)));
          }
        }
      }
      return total.divide(-k);
    }
  };

  @Override
  public Z next() {
    final int n = mTotals.size();
    if (n == 0) {
      mTotals.add(Z.ZERO);
      mDegrees.add(new Z[0]);
      return Z.ZERO;
    }
    final Z[] counts = new Z[n];
    counts[0] = n == 1 ? Z.ONE : Z.ZERO;
    Z total = counts[0];
    for (int k = 1; k < n; ++k) {
      // Remove forbidden child types of outdegree k from the universal multiset.
      final int vertices = n - 1;
      Z count = mMultisets.get(vertices, k);
      for (int j = 1; j <= Math.min(k, (vertices - k) / k); ++j) {
        for (int i = (k + 1) * j; i <= vertices - k + j; ++i) {
          count = count.add(mExclusions.get(i, j, k).multiply(mMultisets.get(vertices - i, k - j)));
        }
      }
      counts[k] = count;
      total = total.add(count);
    }
    mDegrees.add(counts);
    mTotals.add(total);
    return total;
  }
}
