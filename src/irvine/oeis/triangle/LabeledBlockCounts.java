package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.MemoryFunctionInt3;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Cached counts and statistics for labeled set partitions with bounded block sizes.
 * @author Gregory Morse
 */
public final class LabeledBlockCounts {
  private final List<Z[]> mBinomial = new ArrayList<>();
  private final List<List<Z>> mUpper = new ArrayList<>();
  private final List<List<Z>> mLower = new ArrayList<>();
  private final List<Z[]> mLargeBlocks = new ArrayList<>(List.<Z[]>of(new Z[] {Z.ONE}));
  private final MemoryFunctionInt3<Z> mIntervals = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int lo, final int hi) {
      Z total = interval(n, lo, hi - 1);
      Z multiplicity = Z.ONE;
      for (int j = 1, r = n - hi; r >= 0; ++j, r -= hi) {
        multiplicity = multiplicity.multiply(binomial(r + hi)[hi]).divide(j);
        total = total.add(multiplicity.multiply(interval(r, lo, hi - 1)));
      }
      return total;
    }
  };

  /**
   * Retrieve a row of Pascal's triangle.
   * @param n row index
   * @return the row
   */
  public Z[] binomial(final int n) {
    while (mBinomial.size() <= n) {
      final int k = mBinomial.size();
      final Z[] row = new Z[k + 1];
      row[0] = Z.ONE;
      row[k] = Z.ONE;
      for (int j = 1; j < k; ++j) {
        row[j] = mBinomial.get(k - 1)[j - 1].add(mBinomial.get(k - 1)[j]);
      }
      mBinomial.add(row);
    }
    return mBinomial.get(n);
  }

  private List<Z> column(final List<List<Z>> columns, final int k) {
    while (columns.size() <= k) {
      columns.add(new ArrayList<>(List.of(Z.ONE)));
    }
    return columns.get(k);
  }

  /**
   * Count partitions with maximum block size at most k.
   * @param n number of labels
   * @param k maximum block size
   * @return the count
   */
  public Z upper(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k <= 0) {
      return Z.ZERO;
    }
    if (k >= n) {
      return Functions.BELL.z(n);
    }
    if (k == 1) {
      return Z.ONE;
    }
    final List<Z> values = column(mUpper, k);
    while (values.size() <= n) {
      final int i = values.size();
      Z total = upper(i, k - 1);
      Z multiplicity = Z.ONE;
      // Adjoin exactly j unordered blocks of size k to smaller blocks.
      for (int j = 1, remaining = i - k; remaining >= 0; ++j, remaining -= k) {
        multiplicity = multiplicity.multiply(binomial(remaining + k)[k]).divide(j);
        total = total.add(multiplicity.multiply(upper(remaining, k - 1)));
      }
      values.add(total);
    }
    return values.get(n);
  }

  /**
   * Count partitions with minimum block size at least k.
   * @param n number of labels
   * @param k minimum block size
   * @return the count
   */
  public Z lower(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n < k) {
      return Z.ZERO;
    }
    if (k <= 1) {
      return Functions.BELL.z(n);
    }
    if (n < 2L * k) {
      return Z.ONE;
    }
    final List<Z> values = column(mLower, k);
    while (values.size() <= n) {
      final int i = values.size();
      Z total = i < k ? Z.ZERO : Z.ONE;
      // Apart from the one-block partition, the block containing 1 leaves at least k labels.
      if (i >= 2L * k) {
        final Z[] choose = binomial(i - 1);
        for (int j = k; j <= i - k; ++j) {
          total = total.add(choose[j - 1].multiply(values.get(i - j)));
        }
      }
      values.add(total);
    }
    return values.get(n);
  }

  /**
   * Count choices of mutually disjoint, unordered blocks of a common size.
   * @param n number of labels
   * @param size size of a block
   * @param count number of blocks
   * @return the count
   */
  public Z select(final int n, final int size, final int count) {
    Z result = Z.ONE;
    for (int k = 0; k < count; ++k) {
      result = result.multiply(binomial(n - k * size)[size]).divide(k + 1);
    }
    return result;
  }

  /**
   * Count partitions having a specified number of extreme-size blocks.
   * @param n number of labels
   * @param k number of extreme-size blocks
   * @param minimal count smallest rather than largest blocks
   * @return the count
   */
  public Z extremeMultiplicity(final int n, final int k, final boolean minimal) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z result = Z.ZERO;
    for (int s = 1; s <= n / k; ++s) {
      final int r = n - k * s;
      final Z choices = minimal ? lower(r, s + 1) : upper(r, s - 1);
      if (!choices.isZero()) {
        result = result.add(select(n, s, k).multiply(choices));
      }
    }
    return result;
  }

  /**
   * Count all occurrences of extreme-size blocks.
   * @param n number of labels
   * @param minimal count smallest rather than largest blocks
   * @return number of marked blocks
   */
  public Z totalExtreme(final int n, final boolean minimal) {
    final Z[] choose = binomial(n);
    Z total = Z.ZERO;
    for (int s = 1; s <= n; ++s) {
      final Z rest = minimal ? lower(n - s, s) : upper(n - s, s);
      total = total.add(choose[s].multiply(rest));
    }
    return total;
  }

  /**
   * Count partitions containing at least one block of a particular size.
   * @param n number of labels
   * @param s desired size, or zero to count all partitions
   * @return the count
   */
  public Z presence(final int n, final int s) {
    if (s == 0) {
      return Functions.BELL.z(n);
    }
    Z total = Z.ZERO;
    Z choose = Z.ONE;
    for (int j = 1, r = n - s; r >= 0; ++j, r -= s) {
      choose = choose.multiply(binomial(r + s)[s]).divide(j);
      final Z term = choose.multiply(Functions.BELL.z(r));
      total = (j & 1) == 1 ? total.add(term) : total.subtract(term);
    }
    return total;
  }

  /**
   * Count all marked blocks in partitions whose maximum size is k.
   * @param n number of labels
   * @param k largest size
   * @return number of marked blocks
   */
  public Z blocksAtMaximum(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    final Z[] choose = binomial(n);
    for (int s = 1; s < k; ++s) {
      sum = sum.add(choose[s].multiply(upper(n - s, k).subtract(upper(n - s, k - 1))));
    }
    return k == 0 ? sum : sum.add(choose[k].multiply(upper(n - k, k)));
  }

  private Z interval(final int n, final int lo, final int hi) {
    if (n == 0) {
      return Z.ONE;
    }
    if (lo > n || hi < lo) {
      return Z.ZERO;
    }
    if (hi >= n) {
      return lower(n, lo);
    }
    if (lo == 1) {
      return upper(n, hi);
    }
    if (hi == lo) {
      return n % lo == 0 ? select(n, lo, n / lo) : Z.ZERO;
    }
    return n < 2L * lo ? Z.ZERO : mIntervals.get(n, lo, hi);
  }

  /**
   * Count partitions with a given difference between maximum and minimum size.
   * @param n number of labels
   * @param k difference
   * @return the count
   */
  public Z gap(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int s = 1; s <= n - k; ++s) {
      if (k == 0) {
        if (n % s == 0) {
          total = total.add(select(n, s, n / s));
        }
      } else {
        total = total.add(interval(n, s, s + k)).subtract(interval(n, s + 1, s + k))
          .subtract(interval(n, s, s + k - 1)).add(interval(n, s + 1, s + k - 1));
      }
    }
    return total;
  }

  /**
   * Count partitions with exactly k blocks having size at least three.
   * @param n number of labels
   * @param k number of marked blocks
   * @return the count
   */
  public Z largeBlockMultiplicity(final int n, final int k) {
    while (mLargeBlocks.size() <= n) {
      final int i = mLargeBlocks.size();
      final Z[] column = new Z[i / 3 + 1];
      Arrays.fill(column, Z.ZERO);
      final Z[] choose = binomial(i - 1);
      for (int s = 1; s <= i; ++s) {
        final Z[] source = mLargeBlocks.get(i - s);
        final int marked = s >= 3 ? 1 : 0;
        for (int j = 0; j < source.length; ++j) {
          column[j + marked] = column[j + marked].add(choose[s - 1].multiply(source[j]));
        }
      }
      mLargeBlocks.add(column);
    }
    return mLargeBlocks.get(n)[k];
  }
}
