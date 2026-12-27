package irvine.math.graph;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Burnside enumeration by size of unlabeled loopless digraphs or multigraphs.
 * @author Gregory Morse
 */
public final class UnlabeledGraphCounts {

  // Sum over permutation cycle types. Each common prefix of short cycles
  // contributes the same factors, so multiply by them after summing the tails.
  private final boolean mDirected;
  private final int mLimit;
  private final int[] mCounts;
  private final Z[][] mBinomial;

  private UnlabeledGraphCounts(final int n, final int limit, final boolean directed) {
    mDirected = directed;
    mLimit = limit;
    mCounts = new int[n + 1];
    mBinomial = new Z[n * (n - 1) + 1][];
  }

  // Multiply by (1 + x^d)^power or (1 - x^d)^(-power). A missing coefficient denotes zero.
  private void multiply(final Z[] p, final int d, final int power) {
    if (power > 0 && d <= mLimit) {
      if (mBinomial[power] == null) {
        mBinomial[power] = new Z[(mDirected ? Math.min(mLimit, power) : mLimit) + 1];
        for (int j = 1; j < mBinomial[power].length; ++j) {
          mBinomial[power][j] = Binomial.binomial(mDirected ? power : power + j - 1, j);
        }
      }
      final Z[] binom = mBinomial[power];
      for (int i = mLimit - d; i >= 0; --i) {
        if (p[i] != null) {
          for (int j = 1, k = d + i; j < binom.length && k <= mLimit; ++j, k += d) {
            final Z x = p[i].multiply(binom[j]);
            p[k] = p[k] == null ? x : p[k].add(x);
          }
        }
      }
    }
  }

  private Z[] sum(final int remaining, final int min, final Z weight) {
    final Z[] row = new Z[mLimit + 1];
    if (remaining == 0) {
      row[0] = weight;
      return row;
    }
    for (int i = min; i <= remaining; ++i) {
      if (i <= remaining / 2 || i == remaining) {
        Z w = weight;
        for (int c = 1, r = remaining - i; r >= 0; ++c, r -= i) {
          // n! / product i^c c! counts permutations of this cycle type.
          w = w.divide((long) i * c);
          if (r == 0 || r > i) {
            mCounts[i] = c;
            final Z[] p = sum(r, i + 1, w);
            mCounts[i] = 0;
            // Combine the orbits of length i, including those between
            // this block and shorter cycles of lengths dividing i.
            int power = mDirected ? c * (i * c - 1) : c * ((i - 1) / 2) + i * c * (c - 1) / 2;
            for (int j = 1; j < i; ++j) {
              if (mCounts[j] > 0) {
                final int g = Functions.GCD.i(i, j);
                final int count = (mDirected ? 2 : 1) * c * mCounts[j] * g;
                if (g == j) {
                  power += count;
                } else {
                  multiply(p, i * j / g, count);
                }
              }
            }
            multiply(p, i, power);
            // In an even cycle the antipodal edges form a shorter orbit.
            if (!mDirected && (i & 1) == 0) {
              multiply(p, i / 2, c);
            }
            for (int k = 0; k <= mLimit; ++k) {
              if (p[k] != null) {
                row[k] = row[k] == null ? p[k] : row[k].add(p[k]);
              }
            }
          }
        }
      }
    }
    return row;
  }

  private Polynomial<Z> count(final int n) {
    final Z f = Functions.FACTORIAL.z(n);
    final Z[] p = sum(n, 1, f);
    final Polynomial<Z> row = new Polynomial<>("x", Z.ZERO, Z.ONE);
    for (final Z c : p) {
      row.add(c == null ? Z.ZERO : c.divide(f));
    }
    return row;
  }

  /**
   * Count unlabeled loopless directed graphs.
   * @param n number of vertices
   * @param limit maximum number of arcs
   * @return counts by number of arcs
   */
  public static Polynomial<Z> digraphs(final int n, final int limit) {
    return new UnlabeledGraphCounts(n, Math.min(limit, n * (n - 1)), true).count(n);
  }

  /**
   * Count unlabeled loopless undirected multigraphs.
   * @param n number of vertices
   * @param limit maximum number of edges
   * @return counts by number of edges
   */
  public static Polynomial<Z> multigraphs(final int n, final int limit) {
    return new UnlabeledGraphCounts(n, limit, false).count(n);
  }
}
