package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402467 Number of essential acyclic digraphs (or DAGs) on n labeled nodes in which every node has in-degree at most 3.
 * @author Gregory Morse
 */
public class A402467 extends Sequence0 {

  // After Tyler Satchel Orden. Index by the counts of vertices of
  // in-degree 0, 1 and 2. A marked sink cannot have as its parent set
  // a vertex together with all of that vertex's parents (a covered arc).
  private final List<Z[][][]> mCounts = new ArrayList<>();

  private void mark(final Z[][][] row, final int n, final int t) {
    final int m = n - t;
    final Z[][][] prev = mCounts.get(m);
    final Z choose = Binomial.binomial(n, t);
    final Z pairs = Binomial.binomial(m, 2);
    final Z triples = Binomial.binomial(m, 3);
    final Z[][] binomial = new Z[t + 1][];
    for (int r = 0; r <= t; ++r) {
      binomial[r] = new Z[r + 1];
      for (int s = 0; s <= r; ++s) {
        binomial[r][s] = Binomial.binomial(r, s);
      }
    }
    final Z[][] powers = new Z[m + 1][t + 1];
    for (int k = 0; k <= m; ++k) {
      powers[k][0] = Z.ONE;
      final Z choices = triples.subtract(k);
      for (int r = 1; r <= t; ++r) {
        powers[k][r] = powers[k][r - 1].multiply(choices);
      }
    }
    for (int i = 0; i <= m; ++i) {
      for (int j = 0; j <= m - i; ++j) {
        for (int k = 0; k <= m - i - j; ++k) {
          if (prev[i][j][k].isZero()) {
            continue;
          }
          final Z pairChoices = pairs.subtract(j);
          final Z base = prev[i][j][k].multiply(choose);
          for (int a = 0; a <= t; ++a) {
            Z one = base.multiply(binomial[t][a]);
            for (int b = 0; b <= t - a && !one.isZero(); ++b, one = one.multiply(m - i)) {
              final int remaining = t - a - b;
              Z two = one.multiply(binomial[t - a][b]);
              for (int c = 0; c <= remaining && !two.isZero(); ++c, two = two.multiply(pairChoices)) {
                final Z ways = two.multiply(binomial[remaining][c]).multiply(powers[k][remaining - c]);
                final Z[] line = row[i + a][j + b];
                line[k + c] = line[k + c].signedAdd((t & 1) != 0, ways);
              }
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    final int n = mCounts.size();
    final Z[][][] row = new Z[n + 1][][];
    for (int i = 0; i <= n; ++i) {
      row[i] = new Z[n - i + 1][];
      for (int j = 0; j <= n - i; ++j) {
        row[i][j] = new Z[n - i - j + 1];
        Arrays.fill(row[i][j], Z.ZERO);
      }
    }
    if (n == 0) {
      row[0][0][0] = Z.ONE;
    }
    for (int t = 1; t <= n; ++t) {
      mark(row, n, t);
    }
    mCounts.add(row);
    Z sum = Z.ZERO;
    for (final Z[][] plane : row) {
      for (final Z[] line : plane) {
        for (final Z v : line) {
          sum = sum.add(v);
        }
      }
    }
    return sum;
  }
}
