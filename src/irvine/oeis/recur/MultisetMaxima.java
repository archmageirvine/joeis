package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts maxima in linear and circular arrangements of a uniform multiset.
 * The recurrence is the one given by Andrew Howroyd in A334774 and A334778.
 * @author Gregory Morse
 */
public class MultisetMaxima {
  private final int mCopies;
  private final List<Z[][]> mLevels = new ArrayList<>();

  /**
   * Choose the number of copies of each label.
   * @param copies number of copies
   */
  public MultisetMaxima(final int copies) {
    mCopies = copies;
  }

  private Z count(final int n, final int p, final int q) {
    if (p < 0 || p > (long) mCopies * (n - 1) || q > (long) mCopies * n - 1) {
      return Z.ZERO;
    }
    if (n == 1) {
      return p == 0 ? Binomial.binomial(mCopies - 1, q) : Z.ZERO;
    }
    while (mLevels.size() <= n) {
      mLevels.add(new Z[0][]);
    }
    Z[][] level = mLevels.get(n);
    if (p >= level.length) {
      level = Arrays.copyOf(level, Math.max(p + 1, 2 * level.length));
      mLevels.set(n, level);
    }
    if (level[p] == null) {
      level[p] = new Z[q + 1];
    } else if (q >= level[p].length) {
      level[p] = Arrays.copyOf(level[p], Math.max(q + 1, 2 * level[p].length));
    }
    if (level[p][q] == null) {
      Z sum = Z.ZERO;
      for (int i = 0; i <= Math.min(mCopies, p); ++i) {
        for (int j = 0; j <= Math.min(mCopies - i, q); ++j) {
          final Z rest = count(n - 1, p - i, q - j + i);
          if (!rest.isZero()) {
            sum = sum.add(rest.multiply(Binomial.binomial(mCopies + 2L * (q - j) + 1, mCopies - i - j))
              .multiply(Binomial.binomial(q - j + i, i)).multiply(Binomial.binomial(q + 1L, j)));
          }
        }
      }
      level[p][q] = sum;
    }
    return level[p][q];
  }

  /**
   * Count linear arrangements.
   * @param n number of labels
   * @param k number of maxima
   * @return count including endpoint maxima
   */
  public Z linear(final int n, final int k) {
    return count(n, k - 1, 0);
  }

  /**
   * Count circular arrangements with the positions indexed.
   * @param n number of labels
   * @param k number of maxima
   * @return count
   */
  public Z circular(final int n, final int k) {
    if (n <= 1) {
      return n == k ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= Math.min(mCopies, k); ++j) {
      sum = sum.add(Binomial.binomial(mCopies, j).multiply(count(n - 1, k - j, j - 1)));
    }
    return sum.multiply(n);
  }
}
