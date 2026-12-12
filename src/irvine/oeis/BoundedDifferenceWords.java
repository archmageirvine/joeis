package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts zero-sum words with each difference through a fixed order in the alphabet.
 * @author Gregory Morse
 */
public class BoundedDifferenceWords extends UpperLeftTriangle {

  private final int mOrder;
  private final int[][] mCoefficients;
  private final Map<Integer, List<Z>> mCompleted = new HashMap<>();
  private Column mColumn;

  /**
   * Construct the array of word counts, read by antidiagonals.
   * @param order largest required difference order
   */
  public BoundedDifferenceWords(final int order) {
    super(1, 1, 1, -1);
    if (order < 1) {
      throw new IllegalArgumentException();
    }
    mOrder = order;
    mCoefficients = new int[order + 1][];
    for (int k = 1; k <= order; ++k) {
      mCoefficients[k] = new int[k];
      for (int j = 1; j <= k; ++j) {
        mCoefficients[k][j - 1] = Math.toIntExact(Functions.BINOMIAL.l(k, j)) * ((j & 1) == 0 ? 1 : -1);
      }
    }
    hasRAM(true);
  }

  private int shift(final int order, final int[] digits, final int used) {
    int total = 0;
    for (int j = 0; j < used; ++j) {
      total += mCoefficients[order][j] * digits[j];
    }
    return total;
  }

  private final class Column {
    private final int mBound;
    private final int mAlphabet;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[][] mCounts = {{Z.ONE}};
    private int mLength = 0;

    Column(final int bound) {
      mBound = bound;
      mAlphabet = 2 * bound + 1;
      mTotals.add(Z.ONE);
    }

    private int clip(final int a) {
      return Math.min(Math.max(0, a), mAlphabet);
    }

    private int update(final Z[] window, final int tails, final int tail, final int lo, final int hi, final boolean add) {
      int delta = 0;
      for (int d = lo; d < hi; ++d) {
        final Z[] counts = mCounts[d * tails + tail];
        if (counts != null) {
          for (int i = 0; i < counts.length; ++i) {
            if (counts[i] != null) {
              final int s = i + d;
              if (add) {
                if (window[s] == null) {
                  window[s] = counts[i];
                  ++delta;
                } else {
                  window[s] = window[s].add(counts[i]);
                }
              } else {
                final Z v = window[s].subtract(counts[i]);
                window[s] = v.isZero() ? null : v;
                if (v.isZero()) {
                  --delta;
                }
              }
            }
          }
        }
      }
      return delta;
    }

    private void extend() {
      final boolean evict = mLength >= mOrder;
      final int kept = Math.min(mLength, mOrder - 1);
      final int tails = evict ? mCounts.length / mAlphabet : mCounts.length;
      final int sumSpan = 2 * mBound * Math.max(0, mLength + 1 - mOrder) + 1;
      final Z[][] next = new Z[tails * mAlphabet][];
      final int[] digits = new int[kept];
      Z total = Z.ZERO;
      for (int tail = 0; tail < tails; ++tail) {
        if (!evict && mCounts[tail] == null) {
          continue;
        }
        if (evict) {
          int d = 0;
          while (d < mAlphabet && mCounts[d * tails + tail] == null) {
            ++d;
          }
          if (d == mAlphabet) {
            continue;
          }
        }
        int u = tail;
        int sumDigits = 0;
        for (int j = 0; j < kept; ++j) {
          digits[j] = u % mAlphabet;
          u /= mAlphabet;
          sumDigits += digits[j];
        }
        int lo = 0;
        int hi = mAlphabet - 1;
        for (int j = 1; j <= kept; ++j) {
          final int s = shift(j, digits, j);
          lo = Math.max(lo, -mBound - s);
          hi = Math.min(hi, mBound - s);
        }
        if (lo > hi) {
          continue;
        }
        final Z[] window = evict ? new Z[sumSpan] : null;
        final int top = evict ? shift(mOrder, digits, kept) : 0;
        int oldLo = 0;
        int oldHi = 0;
        int nonzero = 0;
        Z[] weights = evict ? null : mCounts[tail];
        for (int d = lo; d <= hi; ++d) {
          if (evict) {
            // The highest difference allows one interval of evicted digits.
            final int center = (mOrder & 1) == 0 ? -top - d : top + d;
            final int a = clip(center - mBound);
            final int b = clip(center + mBound + 1);
            if (a != oldLo || b != oldHi) {
              nonzero += update(window, tails, tail, oldLo, Math.min(oldHi, a), false);
              nonzero += update(window, tails, tail, Math.max(oldLo, b), oldHi, false);
              nonzero += update(window, tails, tail, a, Math.min(b, oldLo), true);
              nonzero += update(window, tails, tail, Math.max(a, oldHi), b, true);
              oldLo = a;
              oldHi = b;
              weights = nonzero == 0 ? null : window.clone();
            }
          }
          if (weights != null) {
            next[tail * mAlphabet + d] = weights;
            final int s = (mLength + 1) * mBound - sumDigits - d;
            if (s >= 0 && s < weights.length && weights[s] != null) {
              total = total.add(weights[s]);
            }
          }
        }
      }
      mCounts = next;
      mTotals.add(total);
      ++mLength;
    }

    Z count(final int n) {
      while (mLength < n) {
        extend();
      }
      return mTotals.get(n);
    }
  }

  private Z search(final int[] digits, final int n, final int bound, final int index, final int sum) {
    if (index == n) {
      return sum == 0 ? Z.ONE : Z.ZERO;
    }
    // At very wide alphabets, stay exact without allocating a dense
    // suffix array that cannot fit. The sum constraint fixes the last digit.
    final int slack = (n - index - 1) * bound;
    int lo = Math.max(-bound, -slack - sum);
    int hi = Math.min(bound, slack - sum);
    for (int k = 1; k <= Math.min(index, mOrder); ++k) {
      int partial = 0;
      for (int j = 1; j <= k; ++j) {
        partial += mCoefficients[k][j - 1] * digits[index - j];
      }
      lo = Math.max(lo, -bound - partial);
      hi = Math.min(hi, bound - partial);
    }
    Z count = Z.ZERO;
    for (int d = lo; d <= hi; ++d) {
      digits[index] = d;
      count = count.add(search(digits, n, bound, index + 1, sum + d));
    }
    return count;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (mColumn != null && mColumn.mBound == k) {
      return mColumn.count(n);
    }
    final List<Z> previous = mCompleted.get(k);
    if (previous != null && previous.size() > n) {
      return previous.get(n);
    }
    long profiles = 1;
    final int alphabet = 2 * k + 1;
    for (int j = 0; j < Math.min(n, mOrder); ++j) {
      profiles *= alphabet;
      if (profiles > 500000) {
        return search(new int[n], n, k, 0, 0);
      }
    }
    if (mColumn != null) {
      mCompleted.put(mColumn.mBound, mColumn.mTotals);
    }
    mColumn = new Column(k);
    // When revisiting a column in the antidiagonal traversal, retain a
    // few future totals so it need not be rebuilt on the next diagonal.
    if (previous != null && k <= 32) {
      mColumn.count(n + Math.max(3, n / 6));
    }
    return mColumn.count(n);
  }
}
