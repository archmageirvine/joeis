package irvine.math.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Unlabeled loopless digraphs counted by arcs and connectivity.
 * @author Gregory Morse
 */
public final class DigraphConnectivity {

  /** Connectivity required of the condensation. */
  public enum Kind {
    /** One component. */
    STRONG,
    /** A single source component. */
    INITIAL,
    /** A single source and a single sink component. */
    BOTH
  }

  private static final class Counts {
    private final Z[] mInverse;
    private final Z[] mLog;
    private final Z[] mStrong;
    private final Z[] mMarked;
    private final Z[] mInitial;
    private final Z[] mPair;
    private final Z[] mBoth;

    private Counts(final int size) {
      mInverse = new Z[size];
      mLog = new Z[size];
      mStrong = new Z[size];
      mMarked = new Z[size];
      mInitial = new Z[size];
      mPair = new Z[size];
      mBoth = new Z[size];
    }
  }

  private final Kind mKind;
  private final Map<String, Counts> mFixed = new HashMap<>();
  private final List<Counts> mRows = new ArrayList<>();
  private int mLimit = 1;
  private Counts mCurrent;
  private final List<int[]> mPartitions = new ArrayList<>();
  private int mPart;

  /**
   * Construct a counter.
   * @param kind required connectivity
   */
  public DigraphConnectivity(final Kind kind) {
    mKind = kind;
    mRows.add(new Counts(1));
  }

  // Absent coefficients denote zero.
  private static void add(final Z[] p, final int k, final Z c) {
    final Z t = p[k] == null ? c : p[k].add(c);
    p[k] = t.isZero() ? null : t;
  }

  private static void accumulate(final Z[] sum, final Z[] p, final Z factor) {
    for (int i = 0; i < p.length; ++i) {
      if (p[i] != null) {
        add(sum, i, p[i].multiply(factor));
      }
    }
  }

  private static void product(final Z[] sum, final Z[] a, final Z[] b, final Z factor) {
    for (int i = 0; i < a.length; ++i) {
      if (a[i] != null && !a[i].isZero()) {
        final Z t = a[i].multiply(factor);
        for (int j = 0; j < b.length && i + j < sum.length; ++j) {
          if (b[j] != null && !b[j].isZero()) {
            add(sum, i + j, t.multiply(b[j]));
          }
        }
      }
    }
  }

  private static void divide(final Z[] p, final Z d) {
    for (int j = 0; j < p.length; ++j) {
      if (p[j] != null) {
        p[j] = p[j].divide(d);
      }
    }
  }

  private static void edge(final Z[] p, final int d) {
    for (int k = p.length - 1; k >= d; --k) {
      if (p[k - d] != null) {
        add(p, k, p[k - d]);
      }
    }
  }

  // Add all arc orbits from vertices in a to vertices in b.
  private static void cross(final Z[] p, final int[] a, final int[] b) {
    for (int i = 0; i < a.length; ++i) {
      for (int j = 0; j < b.length; ++j) {
        final int g = Functions.GCD.i(a[i], b[j]);
        final int d = a[i] * b[j] / g;
        if (d < p.length) {
          for (int k = a == b && i == j ? 1 : 0; k < g; ++k) {
            edge(p, d);
          }
        }
      }
    }
  }

  // Split a permutation into two invariant blocks. The marked choice
  // distinguishes its first cycle for logarithmic differentiation.
  private void split(final Counts c, final int[] p, final int[] left, final int i, final int[] right, final int j, final Z ways, final Z marked) {
    final int start = i + j;
    if (start == p.length) {
      if (i != 0 && j != 0) {
        final int[] a = Arrays.copyOf(left, i);
        final int[] b = Arrays.copyOf(right, j);
        final Counts u = mFixed.get(Arrays.toString(a));
        final Counts v = mFixed.get(Arrays.toString(b));
        final Z[] term = Arrays.copyOf(v.mInverse, c.mInverse.length);
        cross(term, a, a);
        cross(term, a, b);
        accumulate(c.mInverse, term, ways.negate());
        if (!marked.isZero()) {
          product(c.mLog, u.mLog, v.mInverse, marked.negate());
        }
        if (mKind != Kind.STRONG) {
          product(c.mMarked, u.mStrong, v.mInverse, ways);
          final Z[] t = Arrays.copyOf(u.mMarked, c.mMarked.length);
          cross(t, a, b);
          if (mKind == Kind.BOTH) {
            product(c.mPair, t, v.mInitial, ways);
          }
          cross(t, b, b);
          accumulate(c.mInitial, t, ways);
        }
      }
      return;
    }
    int r = start + 1;
    while (r < p.length && p[start] == p[r]) {
      ++r;
    }
    final int count = r - start;
    for (int k = 0; k <= count; ++k) {
      Arrays.fill(left, i, i + k, p[start]);
      Arrays.fill(right, j, j + count - k, p[start]);
      final Z choose = Binomial.binomial(count, k);
      split(c, p, left, i + k, right, j + count - k, ways.multiply(choose),
        start == 0 ? choose.multiply(k).divide(count) : marked.multiply(choose));
    }
  }

  private Counts fixed(final int[] p, final int size) {
    final Counts c = new Counts(size);
    c.mInverse[0] = Z.NEG_ONE;
    cross(c.mInverse, p, p);
    split(c, p, new int[p.length], 0, new int[p.length], 0, Z.ONE, Z.ONE);
    // B is the reciprocal of the graphic series, L = -log(B).
    accumulate(c.mLog, c.mInverse, Z.NEG_ONE);
    accumulate(c.mStrong, c.mLog, Z.ONE);
    // Remove repeated cycles of components. A repetition of order d
    // replaces x by x^d and scales the centralizer ratio by d^(length-1).
    for (final Z divisor : Jaguar.factor(Functions.GCD.i(p)).divisors()) {
      final int d = divisor.intValueExact();
      if (d > 1) {
        final int[] reduced = Arrays.stream(p).map(v -> v / d).toArray();
        final Z[] t = mFixed.get(Arrays.toString(reduced)).mStrong;
        final Z scaling = divisor.pow(p.length - 1).negate();
        for (int k = 0; k < t.length && k * d < size; ++k) {
          if (t[k] != null) {
            add(c.mStrong, k * d, t[k].multiply(scaling));
          }
        }
      }
    }
    // M = S B marks a source, I = M X D, J = M X I, where X includes cross arcs.
    accumulate(c.mMarked, c.mStrong, Z.ONE);
    accumulate(c.mInitial, c.mMarked, Z.ONE);
    return c;
  }

  private void append(final int n, final boolean advance) {
    final int size = Math.min(mLimit, n * (n - 1)) + 1;
    if (mCurrent == null) {
      mCurrent = new Counts(size);
      final IntegerPartition partitions = new IntegerPartition(n);
      int[] p;
      while ((p = partitions.next()) != null) {
        mPartitions.add(p.clone());
      }
      mPart = 0;
    }
    final Counts row = mCurrent;
    // Interleave cycle types to balance the cost of the different splits.
    final int batches = Math.max(1, n - 1);
    while (mPart < batches) {
      for (int i = mPart; i < mPartitions.size(); i += batches) {
        final int[] p = mPartitions.get(i);
        final Counts c = fixed(p, size);
        mFixed.put(Arrays.toString(p), c);
        final Z w = IntegerPartition.permCount(p);
        accumulate(row.mStrong, c.mStrong, w);
        accumulate(row.mInverse, c.mInverse, w);
        accumulate(row.mInitial, c.mInitial, w);
        accumulate(row.mPair, c.mPair, w);
      }
      if (++mPart < batches && advance) {
        return;
      }
    }
    final Z f = Functions.FACTORIAL.z(n);
    divide(row.mStrong, f);
    divide(row.mInitial, f);
    divide(row.mInverse, f);
    divide(row.mPair, f);
    // The ordinary generating function for both endpoints is S - S^2 + J/B.
    if (mKind == Kind.BOTH) {
      accumulate(row.mBoth, row.mStrong, Z.ONE);
      for (int k = 1; k < n; ++k) {
        final Counts u = mRows.get(k);
        final Counts v = mRows.get(n - k);
        product(row.mPair, u.mInverse, v.mPair, Z.NEG_ONE);
        product(row.mBoth, u.mStrong, v.mStrong, Z.NEG_ONE);
      }
      accumulate(row.mBoth, row.mPair, Z.ONE);
    }
    mRows.add(row);
    mCurrent = null;
    mPartitions.clear();
  }

  /**
   * Advance the cycle-index sum for the next row. Each connected digraph
   * needs at least n-1 arcs, so spread the work over those leading zeros.
   * @param n number of vertices
   */
  public void prepare(final int n) {
    if (n == mRows.size() && n > 1 && (long) (n - 1) * (n - 2) <= mLimit) {
      mLimit = Math.max(mLimit, n * (n - 1));
      append(n, true);
    }
  }

  /**
   * Count digraphs by number of arcs.
   * @param n number of vertices
   * @param m maximum number of arcs
   * @return counts by number of arcs
   */
  public Polynomial<Z> row(final int n, final int m) {
    final int limit = Math.min(m, n * (n - 1));
    if (limit > mLimit) {
      mCurrent = null;
      mPartitions.clear();
      if ((mRows.size() - 1) * (mRows.size() - 2) > mLimit) {
        mFixed.clear();
        mRows.subList(1, mRows.size()).clear();
      }
      mLimit = Math.max(2 * mLimit, limit);
    }
    while (mRows.size() <= n) {
      append(mRows.size(), false);
    }
    final Counts c = mRows.get(n);
    final Z[] counts = mKind == Kind.STRONG ? c.mStrong : mKind == Kind.INITIAL ? c.mInitial : c.mBoth;
    final Polynomial<Z> row = new Polynomial<>("y", Z.ZERO, Z.ONE);
    for (int k = 0; k <= limit; ++k) {
      row.add(counts[k] == null ? Z.ZERO : counts[k]);
    }
    return row;
  }
}
