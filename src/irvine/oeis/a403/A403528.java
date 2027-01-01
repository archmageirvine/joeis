package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403528 Number of states in the minimal binary automaton with output for the Catalan numbers modulo 2^n.
 * @author Sean A. Irvine
 */
public class A403528 extends Sequence1 {

  // After Alex Shvets

  private int mN = 1;

  private static final class Poly {
    private final int mRows;
    private final int mCols;
    private final long[][] mA;
    private final int mHash;

    Poly(final long[][] a) {
      mRows = a.length;
      mCols = a.length == 0 ? 0 : a[0].length;
      mA = a;
      int h = 31 * mRows + mCols;
      for (final long[] row : a) {
        h = 31 * h + Arrays.hashCode(row);
      }
      mHash = h;
    }

    long get(final int r, final int c) {
      return mA[r][c];
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      if (this == obj) {
        return true;
      }
      if (!(obj instanceof Poly)) {
        return false;
      }
      final Poly p = (Poly) obj;
      if (mRows != p.mRows || mCols != p.mCols) {
        return false;
      }
      for (int r = 0; r < mRows; ++r) {
        if (!Arrays.equals(mA[r], p.mA[r])) {
          return false;
        }
      }
      return true;
    }
  }

  private static Poly make(final long[][] a, final long mask) {
    for (final long[] row : a) {
      for (int j = 0; j < row.length; ++j) {
        row[j] &= mask;
      }
    }
    return new Poly(a);
  }

  private static Poly one() {
    return new Poly(new long[][] {{1}});
  }

  private static Poly mul(final Poly a, final Poly b, final long mask) {
    if (a.mRows == 0 || a.mCols == 0 || b.mRows == 0 || b.mCols == 0) {
      return new Poly(new long[0][0]);
    }

    final long[][] c = new long[a.mRows + b.mRows - 1][a.mCols + b.mCols - 1];
    for (int i = 0; i < a.mRows; ++i) {
      for (int j = 0; j < a.mCols; ++j) {
        final long x = a.get(i, j);
        if (x != 0) {
          for (int k = 0; k < b.mRows; ++k) {
            for (int l = 0; l < b.mCols; ++l) {
              c[i + k][j + l] += x * b.get(k, l);
            }
          }
        }
      }
    }
    return make(c, mask);
  }

  private static Poly add(final Poly a, final Poly b, final long mask) {
    final long[][] c = new long[a.mRows][a.mCols];
    for (int i = 0; i < a.mRows; ++i) {
      for (int j = 0; j < a.mCols; ++j) {
        c[i][j] = a.get(i, j) + b.get(i, j);
      }
    }
    return make(c, mask);
  }

  private static Poly scale(final Poly a, final long x, final long mask) {
    final long[][] c = new long[a.mRows][a.mCols];
    for (int i = 0; i < a.mRows; ++i) {
      for (int j = 0; j < a.mCols; ++j) {
        c[i][j] = a.get(i, j) * x;
      }
    }
    return make(c, mask);
  }

  private static Poly subtract(final Poly a, final Poly b, final long mask) {
    return add(a, scale(b, -1, mask), mask);
  }

  private static Poly power(final Poly a, final int e, final long mask) {
    Poly p = one();
    for (int k = 0; k < e; ++k) {
      p = mul(p, a, mask);
    }
    return p;
  }

  private static Poly extract(final Poly a, final int parity) {
    final int rows = Math.max(0, (a.mRows - parity + 1) / 2);
    final int cols = Math.max(0, (a.mCols - parity + 1) / 2);

    final long[][] c = new long[rows][cols];
    for (int i = 0; i < rows; ++i) {
      for (int j = 0; j < cols; ++j) {
        c[i][j] = a.get(2 * i + parity, 2 * j + parity);
      }
    }
    return new Poly(c);
  }

  private static long binomial(final int n, final int k, final long modulus) {
    Z b = Z.ONE;
    for (int j = 1; j <= k; ++j) {
      b = b.multiply(Z.valueOf(n - j + 1)).divide(Z.valueOf(j));
    }
    return b.mod(Z.valueOf(modulus)).longValue();
  }

  private static final class Triple {
    private final int mA;
    private final int mB;
    private final int mC;

    Triple(final int a, final int b, final int c) {
      mA = a;
      mB = b;
      mC = c;
    }

    @Override
    public int hashCode() {
      return (31 * mA + mB) * 31 + mC;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Triple)) {
        return false;
      }
      final Triple t = (Triple) obj;
      return mA == t.mA && mB == t.mB && mC == t.mC;
    }
  }

  @Override
  public Z next() {
    final int n = mN++;
    if (n > 62) {
      throw new UnsupportedOperationException("Modulus exceeds long capacity");
    }

    final long modulus = 1L << n;
    final long mask = modulus - 1;

    // Q = 1 - x*(1+y)^2.
    final Poly q = make(new long[][] {
      {1, 0, 0},
      {-1, -2, -1}
    }, mask);

    // Q(x^2, y^2).
    final Poly q2 = make(new long[][] {
      {1, 0, 0, 0, 0},
      {0, 0, 0, 0, 0},
      {-1, 0, -2, 0, -1}
    }, mask);

    final Poly d = subtract(q2, mul(q, q, mask), mask);

    // Precompute powers of D and Q2.
    final Poly[] dp = new Poly[n];
    final Poly[] qp = new Poly[n + 1];

    dp[0] = one();
    qp[0] = one();

    for (int k = 1; k < n; ++k) {
      dp[k] = mul(dp[k - 1], d, mask);
    }
    for (int k = 1; k <= n; ++k) {
      qp[k] = mul(qp[k - 1], q2, mask);
    }

    // G = sum C(n+j-1,j) D^j Q2^(n-j).
    Poly g = null;
    for (int j = 0; j < n; ++j) {
      final Poly term = scale(
        mul(dp[j], qp[n - j], mask),
        binomial(n + j - 1, j, modulus), mask);
      g = g == null ? term : add(g, term, mask);
    }

    // Initial numerator: (1-y) Q^(2n-1).
    final Poly initial = mul(
      new Poly(new long[][] {{1, -1}}),
      power(q, 2 * n - 1, mask), mask);

    // Construct the reachable automaton.
    final ArrayList<Poly> states = new ArrayList<>();
    final ArrayList<Long> output = new ArrayList<>();
    final ArrayList<int[]> edges = new ArrayList<>();
    final Map<Poly, Integer> index = new HashMap<>();

    states.add(initial);
    index.put(initial, 0);

    for (int pos = 0; pos < states.size(); ++pos) {
      final Poly p = states.get(pos);
      output.add(p.get(0, 0));

      final Poly f = mul(p, g, mask);
      final int[] next = new int[2];

      for (int digit = 0; digit < 2; ++digit) {
        final Poly child = extract(f, digit);
        Integer id = index.get(child);
        if (id == null) {
          id = states.size();
          index.put(child, id);
          states.add(child);
        }
        next[digit] = id;
      }
      edges.add(next);
    }

    // Initial partition: equal output values.
    int[] labels = new int[states.size()];
    final Map<Long, Integer> initialClasses = new HashMap<>();

    for (int i = 0; i < labels.length; ++i) {
      final Long value = output.get(i);
      Integer id = initialClasses.get(value);
      if (id == null) {
        id = initialClasses.size();
        initialClasses.put(value, id);
      }
      labels[i] = id;
    }

    int oldSize = initialClasses.size();

    // Moore minimization.
    while (true) {
      final Map<Triple, Integer> classes = new HashMap<>();
      final int[] refined = new int[labels.length];

      for (int i = 0; i < labels.length; ++i) {
        final int[] e = edges.get(i);
        final Triple key = new Triple(labels[i], labels[e[0]], labels[e[1]]);

        Integer id = classes.get(key);
        if (id == null) {
          id = classes.size();
          classes.put(key, id);
        }
        refined[i] = id;
      }

      final int newSize = classes.size();
      if (newSize == oldSize) {
        return Z.valueOf(newSize);
      }

      labels = refined;
      oldSize = newSize;
    }
  }
}
