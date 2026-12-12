package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Counts rooted identity trees by size and root outdegree.
 * @author Gregory Morse
 */
public final class IdentityTreeRootDegrees {

  private final int mDegreeLimit;
  private final List<Z> mPopulation = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private final List<Z> mSlope = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mMarked = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z[]> mForests = new ArrayList<>();
  private final List<Integer> mMinimum = new ArrayList<>(List.of(0));
  private int mChild = 1;
  private int mTaken = 0;

  /**
   * Construct a counter which computes at most the specified root degree.
   * @param degreeLimit largest degree to compute
   */
  public IdentityTreeRootDegrees(final int degreeLimit) {
    mDegreeLimit = degreeLimit;
    mForests.add(new Z[] {Z.ONE});
  }

  /** Construct the full table. */
  public IdentityTreeRootDegrees() {
    this(Integer.MAX_VALUE);
  }

  private void population(final int last) {
    while (mPopulation.size() <= last) {
      // I(x)/x = product (1+x^i)^I(i). Logarithmic differentiation
      // gives the divisor recurrence of A004111. Only earlier sizes
      // enter, so the population is generated once for the whole table.
      final int n = mPopulation.size() - 1;
      Z h = Z.ZERO;
      Z marked = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final int k = d.intValueExact();
        final Z pop = mPopulation.get(k);
        final Z signed = (n / k & 1) == 0 ? pop.negate() : pop;
        h = h.add(signed.multiply(k));
        marked = marked.add(signed);
      }
      mSlope.add(h);
      mMarked.add(marked);
      Z sum = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        sum = sum.add(mSlope.get(j).multiply(mPopulation.get(n - j + 1)));
      }
      mPopulation.add(sum.divide(n));
    }
  }

  private void minimum(final int size) {
    while (mMinimum.size() - 1 < mDegreeLimit) {
      while (mChild <= size && mPopulation.get(mChild).compareTo(Z.valueOf(mTaken)) <= 0) {
        ++mChild;
        mTaken = 0;
      }
      final long next = (long) mMinimum.get(mMinimum.size() - 1) + mChild;
      if (next > size) {
        return;
      }
      mMinimum.add((int) next);
      ++mTaken;
    }
  }

  private Z coefficient(final int size, final int k) {
    Z result = Z.ZERO;
    // Newton's identities for a set of k distinct child isomorphism
    // types: k*E_k(x) = sum_i (-1)^(i-1)*I(x^i)*E_{k-i}(x).
    for (int i = 1; i < k; ++i) {
      Z sum = Z.ZERO;
      final int limit = (size - mMinimum.get(k - i)) / i;
      for (int j = 1; j <= limit; ++j) {
        sum = sum.add(mPopulation.get(j).multiply(mForests.get(size - i * j)[k - i]));
      }
      result = (i & 1) == 0 ? result.subtract(sum) : result.add(sum);
    }
    if (size % k == 0) {
      final Z term = mPopulation.get(size / k);
      result = (k & 1) == 0 ? result.subtract(term) : result.add(term);
    }
    return result.divide(k);
  }

  private void ensure(final int last) {
    population(last);
    for (int s = mForests.size(); s <= last; ++s) {
      minimum(s);
      final Z[] row = new Z[mMinimum.size()];
      row[0] = Z.ZERO;
      for (int k = 1; k < row.length; ++k) {
        row[k] = coefficient(s, k);
      }
      mForests.add(row);
    }
  }

  /**
   * Count trees with a given size and root outdegree.
   * @param n number of vertices
   * @param k root outdegree
   * @return the number of trees
   */
  public Z count(final int n, final int k) {
    if (n <= 0 || k < 0 || k >= n || k > mDegreeLimit) {
      return Z.ZERO;
    }
    ensure(n - 1);
    final Z[] row = mForests.get(n - 1);
    return k < row.length ? row[k] : Z.ZERO;
  }

  /**
   * Return the greatest outdegree appearing in the size-n row.
   * @param n number of vertices, at least one
   * @return largest degree
   */
  public int lastDegree(final int n) {
    ensure(n - 1);
    // Increase the size of one largest selected child to fill any slack;
    // there is a path of each size, and the new type cannot repeat.
    return mForests.get(n - 1).length - 1;
  }

  /**
   * Make an indexed view at a fixed degree.
   * @param k root outdegree
   * @return the indexed counting function
   */
  public Function<Long, Z> column(final int k) {
    return n -> count(Math.toIntExact(n), k);
  }

  /**
   * Return the total number of components of all identity forests on n vertices.
   * @param n number of vertices
   * @return the sum of forest cardinalities
   */
  public Z forestSizeSum(final long n) {
    final int size = Math.toIntExact(n);
    population(Math.addExact(size, 1));
    // Differentiate the child-set product with respect to the component
    // marker. Its logarithmic derivative is sum I(k)*x^k/(1+x^k).
    Z total = Z.ZERO;
    for (int j = 1; j <= size; ++j) {
      total = total.add(mMarked.get(j).multiply(mPopulation.get(size - j + 1)));
    }
    return total;
  }
}
