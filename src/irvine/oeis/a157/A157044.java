package irvine.oeis.a157;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A157044 Triangle read by rows: T(n,k) = number of partitions of n into exactly k parts, each &lt;= k.
 * @author Gregory Morse
 */
public class A157044 extends LambdaTable {

  /** Construct the sequence. */
  public A157044() {
    this(false);
  }

  /**
   * Construct the triangle.
   * @param reverse read each row in reverse order
   */
  protected A157044(final boolean reverse) {
    super(1, 1, n -> new Integer[] {1, n}, new Counts(reverse)::get);
  }

  private static final class Counts {
    private final boolean mReverse;
    private Z[][] mRows = new Z[0][];

    private Counts(final boolean reverse) {
      mReverse = reverse;
    }

    private Z get(final int n, final int k) {
      if (n >= mRows.length) {
        extend(Math.max(8, 2 * n));
      }
      return mRows[n][mReverse ? n + 1 - k : k];
    }

    private void extend(final int limit) {
      mRows = new Z[limit + 1][];
      for (int n = 1; n <= limit; ++n) {
        mRows[n] = new Z[n + 1];
      }
      // Subtract 1 from each part. Column k has g.f. x^k [2k-1 choose k]_x.
      final Z[] a = new Z[limit];
      Arrays.fill(a, Z.ZERO);
      a[0] = Z.ONE;
      for (int k = 1; k <= limit; ++k) {
        if (k > 1) {
          // Consecutive Gaussian binomials have ratio (1+x^(k-1))(1-x^(2k-1))/(1-x^k).
          for (int i = limit - k; i >= k - 1; --i) {
            a[i] = a[i].add(a[i - k + 1]);
          }
          for (int i = limit - k; i >= 2 * k - 1; --i) {
            a[i] = a[i].subtract(a[i - 2 * k + 1]);
          }
          for (int i = k; i <= limit - k; ++i) {
            a[i] = a[i].add(a[i - k]);
          }
        }
        for (int i = 0; i <= limit - k; ++i) {
          mRows[i + k][k] = a[i];
        }
      }
    }
  }
}
