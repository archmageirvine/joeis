package irvine.math.group;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts of matrices over finite fields by primary rational canonical form.
 * @author Gregory Morse
 */
public final class MatrixPrimaryCounts {
  /** Restrictions on the partition at a monic irreducible factor. */
  public enum Mode {
    /** Allow any primary partition. */
    ALL,
    /** Allow only a single block of size one. */
    SQUAREFREE,
    /** Allow only one block at each irreducible. */
    CYCLIC,
    /** Allow only blocks of size one. */
    SEMISIMPLE,
    /** Allow only primary parts that are squares in characteristic two. */
    BINARY_SQUARE
  }

  private final int mQ;
  private final Mode mMode;
  private final int mMinDegree;
  private final int mMaxDegree;
  private Q[][] mCounts = new Q[0][];
  private Z[] mGroupOrders = new Z[0];

  /**
   * Choose the primary form and the allowed degrees of irreducible factors.
   * @param q field order
   * @param mode restriction on each primary partition
   * @param minDegree smallest allowed degree
   * @param maxDegree largest allowed degree
   */
  public MatrixPrimaryCounts(final int q, final Mode mode, final int minDegree, final int maxDegree) {
    if (mode == Mode.BINARY_SQUARE && q != 2) {
      throw new IllegalArgumentException("Binary square mode requires GF(2)");
    }
    mQ = q;
    mMode = mode;
    mMinDegree = minDegree;
    mMaxDegree = maxDegree;
  }

  private static Z[] orders(final Z q, final int limit) {
    final Z[] gl = new Z[limit + 1];
    gl[0] = Z.ONE;
    Z power = Z.ONE;
    for (int n = 1; n <= limit; ++n) {
      final Z previous = power;
      power = power.multiply(q);
      gl[n] = gl[n - 1].multiply(previous).multiply(power.subtract(1));
    }
    return gl;
  }

  private static Q[][] zeroTable(final int limit) {
    final Q[][] a = new Q[limit + 1][];
    for (int n = 0; n <= limit; ++n) {
      a[n] = new Q[n + 1];
      Arrays.fill(a[n], Q.ZERO);
    }
    return a;
  }

  private Q[] primary(final int degree, final int limit) {
    final Z u = Z.valueOf(mQ).pow(degree);
    final Q[] a = new Q[limit + 1];
    a[0] = Q.ZERO;
    if (mMode == Mode.BINARY_SQUARE) {
      a[1] = new Q(Z.ONE, u.subtract(1));
      for (int m = 2; m <= limit; ++m) {
        final IntegerPartition partitions = new IntegerPartition(m);
        final int[] multiplicities = new int[m + 1];
        Q sum = Q.ZERO;
        int[] partition;
        while ((partition = partitions.next()) != null) {
          IntegerPartition.toCountForm(partition, multiplicities);
          if (NilpotentMatrixCounts.isBinarySquare(multiplicities, partition.length)) {
            sum = sum.add(new Q(Z.ONE, GeneralLinearCycleIndex.kung(degree, multiplicities, mQ)));
          }
        }
        a[m] = sum;
      }
    } else if (mMode == Mode.CYCLIC) {
      a[1] = new Q(Z.ONE, u.subtract(1));
      for (int m = 2; m <= limit; ++m) {
        a[m] = a[m - 1].divide(u);
      }
    } else {
      final Z[] gl = orders(u, limit);
      for (int m = 1; m <= limit; ++m) {
        final Z numerator = mMode == Mode.ALL ? u.pow((long) m * (m - 1)) : Z.ONE;
        a[m] = new Q(numerator, gl[m]);
      }
    }
    return a;
  }

  private Q[][] incorporate(final Q[][] previous, final int d, final Z irreducibles) {
    final int limit = previous.length - 1;
    final int bound = limit / d;
    final Q[] local = primary(d, mMode == Mode.SQUAREFREE ? 1 : bound);
    final Q[][] result = new Q[limit + 1][];
    for (int n = 0; n <= limit; ++n) {
      result[n] = previous[n].clone();
    }
    Q[] power = new Q[bound + 1];
    Arrays.fill(power, Q.ZERO);
    power[0] = Q.ONE;
    // Choose r distinct irreducibles of degree d, then give each a nonempty primary part.
    for (int r = 1; r <= bound && irreducibles.compareTo(r) >= 0; ++r) {
      final Q[] next = new Q[bound + 1];
      Arrays.fill(next, Q.ZERO);
      final Z choose = Binomial.binomial(irreducibles, r);
      for (int m = r; m <= bound; ++m) {
        Q sum = Q.ZERO;
        for (int j = 1; j < local.length && j <= m - r + 1; ++j) {
          sum = sum.add(power[m - j].multiply(local[j]));
        }
        next[m] = sum;
        if (sum.signum() != 0) {
          final int shift = d * m;
          final Q weight = sum.multiply(choose);
          for (int n = 0; n <= limit - shift; ++n) {
            for (int k = 0; k <= n; ++k) {
              if (previous[n][k].signum() != 0) {
                result[n + shift][k + r] = result[n + shift][k + r].add(previous[n][k].multiply(weight));
              }
            }
          }
        }
      }
      power = next;
    }
    return result;
  }

  private void build(final int limit) {
    mCounts = zeroTable(limit);
    mCounts[0][0] = Q.ONE;
    mGroupOrders = orders(Z.valueOf(mQ), limit);
    final Z[] proper = new Z[limit + 1];
    Arrays.fill(proper, Z.ZERO);
    Z fieldSize = Z.ONE;
    for (int d = 1; d <= Math.min(limit, mMaxDegree); ++d) {
      fieldSize = fieldSize.multiply(mQ);
      // Subtract elements of the proper subfields of GF(q^d).
      final Z exact = fieldSize.subtract(proper[d]);
      for (int j = d; j <= limit - d; j += d) {
        proper[j + d] = proper[j + d].add(exact);
      }
      if (d >= mMinDegree) {
        mCounts = incorporate(mCounts, d, exact.divide(d));
      }
    }
  }

  /**
   * Get counts indexed by the number of distinct irreducible factors.
   * @param n matrix dimension
   * @return the row, excluding trailing zero counts
   */
  public Z[] row(final int n) {
    if (n >= mCounts.length) {
      build(n + Math.max(4, n / 4));
    }
    int last = n;
    while (last > 0 && mCounts[n][last].signum() == 0) {
      --last;
    }
    final Z[] result = new Z[last + 1];
    for (int k = 0; k <= last; ++k) {
      final Q count = mCounts[n][k].multiply(mGroupOrders[n]);
      if (!count.isInteger()) {
        throw new ArithmeticException("Nonintegral matrix count");
      }
      result[k] = count.num();
    }
    return result;
  }
}
