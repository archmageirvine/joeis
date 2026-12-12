package irvine.oeis;

import java.util.Arrays;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Counts rooted unlabeled trees with monotone outdegrees.
 * @author Gregory Morse
 */
public final class MonotoneLimbTrees {

  private final boolean mThickening;
  private final boolean mIdentity;
  private final int mMaxDegree;
  private Z[][] mTrees = {new Z[0], {Z.ONE}};
  private Z[] mTotals = {Z.ZERO, Z.ONE};

  /**
   * Construct the tree counter.
   * @param thickening non-leaf child degrees are at least the parent's degree;
   * otherwise all child degrees are at most the parent's degree
   * @param identity require all rooted automorphisms to be trivial
   * @param maxDegree maximum outdegree anywhere in the tree
   */
  public MonotoneLimbTrees(final boolean thickening, final boolean identity, final int maxDegree) {
    if (maxDegree < 0) {
      throw new IllegalArgumentException();
    }
    mThickening = thickening;
    mIdentity = identity;
    mMaxDegree = maxDegree;
  }

  /**
   * Construct a tree counter with no outdegree bound.
   * @param thickening use the non-leaf thickening rule instead of thinning
   * @param identity require all rooted automorphisms to be trivial
   */
  public MonotoneLimbTrees(final boolean thickening, final boolean identity) {
    this(thickening, identity, Integer.MAX_VALUE);
  }

  private static Z[] zeros(final int length) {
    final Z[] a = new Z[length];
    Arrays.fill(a, Z.ZERO);
    return a;
  }

  private Z coefficient(final Z[][] forest, final Z[] population, final int minimum, final int e, final int j) {
    Z sum = Z.ZERO;
    // j*F_j(x) = sum_i sign(i)*B(x^i)*F_{j-i}(x). A multiset uses
    // all plus signs; a set alternates the signs to prevent repetition.
    for (int i = 1; i < j; ++i) {
      Z convolution = Z.ZERO;
      for (int s = minimum, end = (e - minimum * (j - i)) / i; s <= end; ++s) {
        final Z suffix = forest[j - i][e - i * s];
        if (!suffix.isZero()) {
          convolution = convolution.add(population[s + 1].multiply(suffix));
        }
      }
      sum = mIdentity && (i & 1) == 0 ? sum.subtract(convolution) : sum.add(convolution);
    }
    if (e % j == 0) {
      // F_0 has just the constant term.
      final Z single = population[e / j + 1];
      sum = mIdentity && (j & 1) == 0 ? sum.subtract(single) : sum.add(single);
    }
    return sum.divide(j);
  }

  private void degree(final int k, final int last, final Z[] population) {
    final int minimum = mThickening ? k : 1;
    final int excess = last - k - 1;
    final int maxNonleaves = Math.min(k, excess / minimum);
    final Z[][] forest = new Z[maxNonleaves + 1][];
    for (int j = 0; j <= maxNonleaves; ++j) {
      forest[j] = zeros(excess + 1);
    }
    forest[0][0] = Z.ONE;
    // Leaves are a single type. For multisets any number of leaves is
    // allowed; an identity tree can contain at most one leaf at the root.
    if (!mIdentity || k == 1) {
      mTrees[k + 1][k] = Z.ONE;
      population[k + 1] = population[k + 1].add(1);
    }
    for (int e = minimum; e <= excess; ++e) {
      Z total = Z.ZERO;
      for (int j = 1, limit = Math.min(maxNonleaves, e / minimum); j <= limit; ++j) {
        final Z value = coefficient(forest, population, minimum, e, j);
        forest[j][e] = value;
        if (!mIdentity || j >= k - 1) {
          total = total.add(value);
        }
      }
      final int n = k + 1 + e;
      mTrees[n][k] = total;
      population[n] = population[n].add(total);
    }
  }

  private void extend(final int last) {
    mTrees = new Z[last + 1][];
    for (int n = 0; n <= last; ++n) {
      mTrees[n] = zeros(Math.min(n - 1, mMaxDegree) + 1);
    }
    mTrees[1][0] = Z.ONE;
    final Z[] population = zeros(last + 1);
    final int limit = Math.min(last - 1, mMaxDegree);
    // The running population contains the already permitted non-leaf
    // degrees. Within one degree, extra cost s means a child of size s+1,
    // strictly smaller than the tree being computed.
    for (int j = 1; j <= limit; ++j) {
      degree(mThickening ? limit + 1 - j : j, last, population);
    }
    mTotals = population;
    mTotals[1] = Z.ONE;
  }

  private void ensure(final int n) {
    if (n >= mTrees.length) {
      extend(Math.toIntExact(Math.max(n, 3L * mTrees.length / 2)));
    }
  }

  /**
   * Return the number of trees of a given root degree.
   * @param n number of vertices
   * @param k root outdegree
   * @return the number of trees
   */
  public Z count(final int n, final int k) {
    if (k < 0 || k >= n || k > mMaxDegree) {
      return Z.ZERO;
    }
    ensure(n);
    return mTrees[n][k];
  }

  /**
   * Return the number of trees of all root degrees.
   * @param n number of vertices
   * @return the number of trees
   */
  public Z total(final long n) {
    final int size = Math.toIntExact(n);
    ensure(size);
    return mTotals[size];
  }

  /**
   * Return the greatest root degree admitting a tree of size n.
   * @param n number of vertices, at least one
   * @return largest nonzero column
   */
  public int lastDegree(final int n) {
    ensure(n);
    final Z[] row = mTrees[n];
    for (int k = row.length - 1; k > 0; --k) {
      if (!row[k].isZero()) {
        return k;
      }
    }
    return 0;
  }

  /**
   * Make an indexed view for a fixed outdegree.
   * @param k root outdegree
   * @return the indexed counting function
   */
  public Function<Long, Z> column(final int k) {
    return n -> count(Math.toIntExact(n), k);
  }
}
