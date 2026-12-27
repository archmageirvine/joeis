package irvine.oeis.a304;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.DirectArray;

/**
 * A304942 Triangle read by rows: T(n,k) is the number of nonisomorphic binary n X n matrices with k 1's per column under row and column permutations.
 * @author Sean A. Irvine
 */
public class A304942 extends Sequence0 implements DirectArray {

  // After Andrew Howroyd

  private int mN = -1;
  private int mM = 0;

  // Number of k-subsets fixed by the t-th power of the permutation.
  private Z fixed(final int[] q, final int t, final int k) {
    final Z[] counts = new Z[k + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (final int d : q) {
      final int g = Functions.GCD.i(t, d);
      final int length = d / g;
      for (int i = 0; i < g; ++i) {
        for (int j = k; j >= length; --j) {
          counts[j] = counts[j].add(counts[j - length]);
        }
      }
    }
    return counts[k];
  }

  protected Z blocks(final int n, final int m, final int k) {
    if (m == 0 || k == 0 || k == m) {
      return Z.ONE;
    }
    if (k > m) {
      return Z.ZERO;
    }
    final IntegerPartition part = new IntegerPartition(m);
    Z sum = Z.ZERO;
    int[] q;
    while ((q = part.next()) != null) {
      final Z[] f = new Z[n + 1];
      final Z[] counts = new Z[n + 1];
      counts[0] = Z.ONE;
      // Coefficients of exp(Sum_t f(t) * x^t/t) by logarithmic differentiation.
      for (int i = 1; i <= n; ++i) {
        f[i] = fixed(q, i, Math.min(k, m - k));
        Z c = Z.ZERO;
        for (int j = 1; j <= i; ++j) {
          c = c.add(f[j].multiply(counts[i - j]));
        }
        counts[i] = c.divide(i);
      }
      sum = sum.add(counts[n].multiply(IntegerPartition.permCount(q)));
    }
    return sum.divide(Functions.FACTORIAL.z(m));
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return blocks(mN, mN, mM);
  }

  @Override
  public Z a(final long n, final long k) {
    return blocks((int) n, (int) n, (int) k);
  }

}
