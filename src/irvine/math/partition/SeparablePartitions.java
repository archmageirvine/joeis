package irvine.math.partition;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts partitions whose parts can be arranged without equal neighbors.
 * @author Gregory Morse
 */
public final class SeparablePartitions {

  private Z[] mAll = {};
  private Z[] mBad;
  private Z[][] mParts;
  private Z[][] mDistinct;

  private static Z[] zeros(final int size) {
    final Z[] a = new Z[size];
    Arrays.fill(a, Z.ZERO);
    return a;
  }

  private static int capacity(final int n, final int oldSize) {
    return Math.max(n + 1, Math.max(8, 2 * oldSize));
  }

  private void prepare(final int n) {
    if (n < mAll.length) {
      return;
    }
    final int size = capacity(n, mAll.length);
    final Z[] tail = zeros(size);
    mBad = zeros(size);
    tail[0] = Z.ONE;
    for (int h = size - 1; h >= 1; --h) {
      // The offending part h is unique. If there are r other parts, it
      // appears r+2+s times. Shift each other part by h, omitting 2h.
      // Summing s cancels the omitted factor and leaves 1+x^h.
      for (int j = 2 * h; j < size; ++j) {
        mBad[j] = mBad[j].add(tail[j - 2 * h]);
        if (j >= 3 * h) {
          mBad[j] = mBad[j].add(tail[j - 3 * h]);
        }
      }
      for (int j = h; j < size; ++j) {
        tail[j] = tail[j].add(tail[j - h]);
      }
    }
    mAll = tail;
  }

  /**
   * Count separable partitions.
   * @param n partition weight
   * @return the count
   */
  public Z count(final long n) {
    final int k = Math.toIntExact(n);
    prepare(k);
    return mAll[k].subtract(mBad[k]);
  }

  /**
   * Count inseparable partitions.
   * @param n partition weight
   * @return the count
   */
  public Z inseparable(final long n) {
    final int k = Math.toIntExact(n);
    prepare(k);
    return mBad[k];
  }

  private void prepareParts(final int n) {
    if (mParts != null && n < mParts.length) {
      return;
    }
    final int size = capacity(n, mParts == null ? 0 : mParts.length);
    mParts = new Z[size][];
    mParts[0] = zeros(size);
    mParts[0][0] = Z.ONE;
    for (int j = 1; j < size; ++j) {
      mParts[j] = zeros(size);
      for (int r = 1; r <= j; ++r) {
        mParts[j][r] = mParts[j - 1][r - 1].add(mParts[j - r][r]);
      }
    }
  }

  /**
   * Count partitions with at least two parts admitting an alternating arrangement
   * of copies of h and parts other than h.
   * @param n partition weight
   * @param h distinguished part
   * @param ends number of ends occupied by h, or -1 for any
   * @return the count
   */
  public Z alternating(final long n, final int h, final int ends) {
    final int weight = Math.toIntExact(n);
    prepareParts(weight);
    Z total = Z.ZERO;
    for (int q = 1; q <= weight / h; ++q) {
      final int rest = weight - q * h;
      final int first = ends < 0 ? 0 : ends;
      final int last = ends < 0 ? 2 : ends;
      for (int e = first; e <= last; ++e) {
        final int r = q + 1 - e;
        if (r >= 0 && r <= rest && q + r >= 2) {
          final Z all = mParts[rest][r];
          // Remove one h if the candidate list of other parts contains h.
          total = total.add(r > 0 && rest >= h ? all.subtract(mParts[rest - h][r - 1]) : all);
        }
      }
    }
    return total;
  }

  private static Z[][] zeroTable(final int rows, final int cols) {
    final Z[][] a = new Z[rows][];
    for (int j = 0; j < rows; ++j) {
      a[j] = zeros(cols);
    }
    return a;
  }

  private void prepareDistinct(final int n, final int d) {
    if (mDistinct != null && d < mDistinct.length && n < mDistinct[0].length) {
      return;
    }
    final int oldSize = mDistinct == null ? 0 : mDistinct[0].length;
    final int size = n < oldSize ? oldSize : capacity(n, oldSize);
    final int max = Math.max(d, mDistinct == null ? 0 : mDistinct.length - 1);
    final Z[][] tail = zeroTable(max + 1, size);
    final Z[][] bad = zeroTable(max + 1, size);
    final Z[][] without = zeroTable(max, size);
    final Z[] sums = zeros(size);
    tail[0][0] = Z.ONE;
    for (int h = size - 1; h >= 1; --h) {
      final int twice = 2 * h;
      for (int k = 0; k < max; ++k) {
        for (int j = 0; j + twice < size; ++j) {
          // Divide the tail product by the factor for shifted size 2h:
          // 1 + z*x^(2h)/(1-x^(2h)), where z counts distinct parts.
          Z term = tail[k][j];
          if (j >= twice) {
            term = term.subtract(tail[k][j - twice]).add(without[k][j - twice]);
            if (k > 0) {
              term = term.subtract(without[k - 1][j - twice]);
            }
          }
          without[k][j] = term;
          sums[j] = j < h ? term : term.add(sums[j - h]);
          bad[k + 1][j + twice] = bad[k + 1][j + twice].add(sums[j]);
        }
      }
      // Include part h in the tail for the next iteration.
      for (int k = max; k >= 1; --k) {
        Arrays.fill(sums, 0, h, Z.ZERO);
        for (int j = h; j < size; ++j) {
          sums[j] = tail[k - 1][j - h].add(sums[j - h]);
          tail[k][j] = tail[k][j].add(sums[j]);
        }
      }
    }
    for (int k = 1; k <= max; ++k) {
      for (int j = 1; j < size; ++j) {
        tail[k][j] = tail[k][j].subtract(bad[k][j]);
      }
    }
    mDistinct = tail;
  }

  /**
   * Count separable partitions with exactly d distinct part sizes.
   * @param n partition weight
   * @param d number of distinct sizes
   * @return the count
   */
  public Z distinct(final long n, final int d) {
    final int weight = Math.toIntExact(n);
    prepareDistinct(weight, d);
    return mDistinct[d][weight];
  }

  /**
   * Count separable partitions with at most d distinct part sizes.
   * @param n partition weight
   * @param d maximum number of distinct sizes
   * @return the count
   */
  public Z atMostDistinct(final long n, final int d) {
    final int weight = Math.toIntExact(n);
    prepareDistinct(weight, d);
    Z total = Z.ZERO;
    for (int k = 0; k <= d; ++k) {
      total = total.add(mDistinct[k][weight]);
    }
    return total;
  }
}
