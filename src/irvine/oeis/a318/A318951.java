package irvine.oeis.a318;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.matrix.StableRowSumMatrices;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A318951 Array read by rows: T(n,k) is the number of nonisomorphic n X n matrices with nonnegative integer entries and row sums k under row and column permutations, (n &gt;= 1, k &gt;= 0).
 * @author Sean A. Irvine
 */
public class A318951 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A318951(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A318951() {
    super(1);
  }

  // After Andrew Howroyd

  // Number of k-multisets fixed by the t-th power of the permutation.
  private Z fixed(final int[] q, final int t, final int k) {
    final Z[] counts = new Z[k + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (final int d : q) {
      final int g = Functions.GCD.i(t, d);
      final int length = d / g;
      for (int i = 0; i < g; ++i) {
        for (int j = length; j <= k; ++j) {
          counts[j] = counts[j].add(counts[j - length]);
        }
      }
    }
    return counts[k];
  }

  // Fast path for small entries. Retry with arbitrary precision on overflow.
  private Z count(final int n, final int k, final int[] q, final long[] f, final long[][] counts, final long[] work) {
    long period = 1;
    for (final int d : q) {
      period = Math.multiplyExact(period / Functions.GCD.l(period, d), d);
    }
    for (int i = 1; i <= n; ++i) {
      final int h = (int) Functions.GCD.l(period, i);
      if (h < i) {
        f[i] = f[h];
      } else {
        Arrays.fill(work, 0);
        work[0] = 1;
        for (final int d : q) {
          final int g = Functions.GCD.i(i, d);
          final int length = d / g;
          if (length <= k) {
            for (int u = 0; u < g; ++u) {
              for (int j = length; j <= k; ++j) {
                work[j] = Math.addExact(work[j], work[j - length]);
              }
            }
          }
        }
        f[i] = work[k];
      }
    }

    long max = 1;
    for (int i = 1; i <= n; ++i) {
      max = Math.max(max, f[i]);
    }
    // Use a radix small enough to accumulate each convolution column in a long.
    final int bits = Long.numberOfLeadingZeros(Math.multiplyExact(n, max)) - 1;
    if (bits < 6) {
      throw new ArithmeticException();
    }
    final long mask = (1L << bits) - 1;
    final int[] size = new int[n + 1];
    size[0] = 1;
    counts[0][0] = 1;
    int len = 1;
    for (int i = 1; i <= n; ++i) {
      final long[] c = counts[i];
      Arrays.fill(c, 0, len, 0L);
      for (int j = 1; j <= i; ++j) {
        final long mult = f[j];
        if (mult != 0) {
          final long[] v = counts[i - j];
          for (int r = 0; r < size[i - j]; ++r) {
            c[r] += mult * v[r];
          }
        }
      }
      long carry = 0;
      int r = 0;
      for (; r < len || carry != 0; ++r) {
        if (r >= c.length) {
          throw new ArithmeticException();
        }
        carry += r < len ? c[r] : 0;
        c[r] = carry & mask;
        carry >>>= bits;
      }
      final int used = r;
      while (r > 0) {
        --r;
        carry = (carry << bits) + c[r];
        c[r] = carry / i;
        carry %= i;
      }
      r = used;
      while (r > 0 && c[r - 1] == 0) {
        --r;
      }
      size[i] = r;
      len = Math.max(len, r);
    }
    Z result = Z.ZERO;
    for (int i = size[n] - 1; i >= 0; --i) {
      result = result.shiftLeft(bits).add(counts[n][i]);
    }
    return result;
  }

  private final StableRowSumMatrices mPairs = new StableRowSumMatrices(2);
  private final StableRowSumMatrices mTriples = new StableRowSumMatrices(3);

  protected Z rowSumMats(final int n, final int m, final int k) {
    if (k == 0 || n == 0) {
      return Z.ONE;
    }
    if (k == 1 && n <= m) {
      return Functions.PARTITIONS.z(n);
    }
    if ((k == 2 || k == 3) && (long) n * k <= Math.min(m, Character.MAX_VALUE)) {
      return (k == 2 ? mPairs : mTriples).count(n);
    }
    final IntegerPartition part = new IntegerPartition(m);
    Z sum = Z.ZERO;
    final long[] smallF = new long[n + 1];
    final long[][] smallCounts = new long[n + 1][2 * n + 4];
    final long[] work = new long[k + 1];
    int[] q;
    while ((q = part.next()) != null) {
      try {
        final Z c = count(n, k, q, smallF, smallCounts, work);
        sum = sum.add(IntegerPartition.permCount(q).multiply(c));
        continue;
      } catch (final ArithmeticException e) {
        // Fall through to the exact calculation.
      }
      final Z[] f = new Z[n + 1];
      final Z[] counts = new Z[n + 1];
      counts[0] = Z.ONE;
      // Coefficients of exp(Sum_t f(t) * x^t/t) by logarithmic differentiation.
      for (int i = 1; i <= n; ++i) {
        // Equal gcds with each cycle length give identical cycle types.
        int h = 1;
        for (final int d : q) {
          h = Functions.LCM.i(h, Functions.GCD.i(d, i));
        }
        f[i] = h < i ? f[h] : fixed(q, i, k);
        Z c = Z.ZERO;
        for (int j = 1; j <= i; ++j) {
          if (!f[j].isZero()) {
            c = c.add(f[j].multiply(counts[i - j]));
          }
        }
        counts[i] = c.divide(i);
      }
      sum = sum.add(counts[n].multiply(IntegerPartition.permCount(q)));
    }
    return sum.divide(Functions.FACTORIAL.z(m));
  }

  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    return rowSumMats(mM, mM, mN - mM);
  }
}
