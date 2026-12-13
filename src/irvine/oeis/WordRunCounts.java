package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts of words constrained by their maximal runs.
 * @author Gregory Morse
 */
public final class WordRunCounts {

  private final int mAlphabet;
  private final List<Z> mPowers = new ArrayList<>();
  private final List<Z> mZeroFree = new ArrayList<>();
  private final List<List<Z>> mLongest = new ArrayList<>();
  private final List<List<Z>> mShortest = new ArrayList<>();

  /**
   * Choose the alphabet size.
   * @param alphabet number of symbols, including zero
   */
  public WordRunCounts(final int alphabet) {
    mAlphabet = alphabet;
    mPowers.add(Z.ONE);
    mZeroFree.add(Z.ONE);
  }

  /**
   * Unrestricted word count.
   * @param n length
   * @return the number of words
   */
  public Z power(final int n) {
    return power(mPowers, mAlphabet, n);
  }

  private static Z power(final List<Z> powers, final int base, final int n) {
    while (powers.size() <= n) {
      powers.add(powers.get(powers.size() - 1).multiply(base));
    }
    return powers.get(n);
  }

  private static List<Z> column(final List<List<Z>> columns, final int k) {
    while (columns.size() <= k) {
      columns.add(new ArrayList<>());
    }
    return columns.get(k);
  }

  /**
   * Count words with no zero run longer than the given limit.
   * @param n length
   * @param k maximum zero run length
   * @return the number of words
   */
  public Z longestAtMost(final int n, final int k) {
    if (k < 0) {
      return Z.ZERO;
    }
    if (n <= k) {
      return power(n);
    }
    final List<Z> column = column(mLongest, k);
    // The generating function is (1 - x^(k+1)) / (1 - q*x + (q-1)*x^(k+2)).
    while (column.size() <= n - k - 1) {
      final int j = k + 1 + column.size();
      column.add(j == k + 1 ? power(j).subtract(1)
        : column.get(j - k - 2).multiply(mAlphabet).subtract(longestAtMost(j - k - 2, k).multiply(mAlphabet - 1)));
    }
    return column.get(n - k - 1);
  }

  private Z shortestTotal(final List<Z> column, final int k, final int n) {
    if (n < 0) {
      return Z.ZERO;
    }
    return n < k ? power(mZeroFree, mAlphabet - 1, n) : column.get(n - k);
  }

  /**
   * Count words containing a zero, with all zero runs at least as long as the given limit.
   * @param n length
   * @param k positive minimum zero run length
   * @return the number of words
   */
  public Z shortestAtLeast(final int n, final int k) {
    if (k > n) {
      return Z.ZERO;
    }
    final List<Z> column = column(mShortest, k);
    final int c = mAlphabet - 1;
    // Including zero-free words, the generating function is
    // (1 - x + x^k) / ((1 - x)(1 - c*x) - c*x^(k+1)).
    while (column.size() <= n - k) {
      final int j = k + column.size();
      column.add(shortestTotal(column, k, j - 1).multiply(mAlphabet)
        .subtract(shortestTotal(column, k, j - 2).multiply(c))
        .add(shortestTotal(column, k, j - k - 1).multiply(c))
        .add((j == k ? 1 : 0) - (j == 1 ? 1 : 0)));
    }
    return column.get(n - k).subtract(power(mZeroFree, c, n));
  }

  /**
   * Count nonempty length-n words on n symbols with all runs at least k.
   * @param n word length and alphabet size
   * @param k positive run length bound
   * @return the number of words
   */
  public static Z minimum(final int n, final int k) {
    Z sum = Z.ZERO;
    Z colors = Z.valueOf(n);
    for (int r = 1; r <= n / k; ++r) {
      sum = sum.add(colors.multiply(Functions.BINOMIAL.z(n - (k - 1L) * r - 1, r - 1)));
      colors = colors.multiply(n - 1);
    }
    return sum;
  }

  private static Z compositions(final int n, final int r, final int k, final boolean minimum) {
    if (minimum) {
      return (long) r * k > n ? Z.ZERO : Functions.BINOMIAL.z(n - (k - 1L) * r - 1, r - 1);
    }
    if (r > n || (long) r * k < n) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= (n - r) / k; ++j) {
      final Z term = Functions.BINOMIAL.z(r, j).multiply(Functions.BINOMIAL.z(n - (long) j * k - 1, r - 1));
      sum = sum.signedAdd((j & 1) == 0, term);
    }
    return sum;
  }

  /**
   * Count balanced binary words obeying a lower or upper limit on all runs.
   * @param n number of copies of each digit, positive
   * @param k run length bound
   * @param minimum true for a lower bound, false for an upper bound
   * @return the number of words
   */
  public static Z balanced(final int n, final int k, final boolean minimum) {
    if (k == 0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    Z previous = Z.ZERO;
    final int max = minimum ? n / k : n;
    for (int r = 1; r <= max; ++r) {
      final Z current = compositions(n, r, k, minimum);
      sum = sum.add(current.multiply(current.add(previous)));
      previous = current;
    }
    return sum.multiply2();
  }
}
