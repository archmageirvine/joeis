package irvine.oeis.a055;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A055130 Triangle T(n,k) of numbers of k-covers of an unlabeled n-set, k=1..2^n-1.
 * @author Gregory Morse
 */
public class A055130 extends Sequence1 {

  private Z[] mPrev = {Z.ONE};
  private Z[] mRow = mPrev;
  private int mN = 0;
  private int mK = 0;

  // After Andrew Howroyd. Burnside over all families of distinct nonempty subsets.
  private Z[] families(final int n) {
    final int size = Z.ONE.shiftLeft(n).intValueExact();
    final Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    final IntegerPartition part = new IntegerPartition(n);
    int[] p;
    while ((p = part.next()) != null) {
      // The t-th power of the permutation fixes 2^cycles-1 nonempty subsets.
      // Its contribution to the logarithmic derivative is F(t) - 2 F(t/2).
      final Z[] fixed = new Z[size];
      final Z[] f = new Z[size];
      f[0] = Z.ONE;
      for (int t = 1; t < size; ++t) {
        int cycles = 0;
        for (final int r : p) {
          cycles += Functions.GCD.i(t, r);
        }
        fixed[t] = Z.ONE.shiftLeft(cycles).subtract(1);
      }
      for (int t = size - 2; t > 0; t -= 2) {
        fixed[t] = fixed[t].subtract(fixed[t / 2].multiply2());
      }
      final Z weight = IntegerPartition.permCount(p);
      for (int k = 1; k < size; ++k) {
        Z sum = Z.ZERO;
        for (int t = 1; t <= k; ++t) {
          sum = sum.add(fixed[t].multiply(f[k - t]));
        }
        f[k] = sum.divide(k);
        counts[k] = counts[k].add(weight.multiply(f[k]));
      }
    }
    final Z fac = Functions.FACTORIAL.z(n);
    for (int k = 1; k < size; ++k) {
      counts[k] = counts[k].divide(fac);
    }
    return counts;
  }

  @Override
  public Z next() {
    if (++mK >= mRow.length) {
      mPrev = mRow;
      mRow = families(++mN);
      mK = 1;
    }
    // Families missing at least one point correspond to families on n-1 points.
    return mK < mPrev.length ? mRow[mK].subtract(mPrev[mK]) : mRow[mK];
  }
}
