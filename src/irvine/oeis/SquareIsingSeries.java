package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Low-temperature series of the square-lattice Ising model by the finite-lattice method.
 * @author Gregory Morse
 */
public class SquareIsingSeries extends Sequence0 {

  /** Observable obtained from the logarithm of the partition function. */
  public enum Quantity { PARTITION, MAGNETIZATION, SUSCEPTIBILITY, HEAT }

  private final int mQ;
  private final Quantity mQuantity;
  private final List<Z> mLarge = new ArrayList<>();
  private final int mThrough;
  private int mTarget;
  private int mN = -1;
  private Z[] mSeries = new Z[0];
  private Z[] mSum;
  private long[][] mStates;
  private int mWidth;
  private int mHeight;
  private int mColumn;

  /**
   * Construct the series.
   * @param twiceSpin twice the spin
   * @param quantity observable
   */
  protected SquareIsingSeries(final int twiceSpin, final Quantity quantity) {
    this(twiceSpin, quantity, 154);
  }

  /**
   * Construct the series with a preferred stopping point for lookahead.
   * @param twiceSpin twice the spin
   * @param quantity observable
   * @param through last degree to precompute, or zero for uniform bands
   */
  protected SquareIsingSeries(final int twiceSpin, final Quantity quantity, final int through) {
    if (twiceSpin < 4 || twiceSpin > 6) {
      throw new IllegalArgumentException();
    }
    mThrough = through;
    mQ = twiceSpin;
    mQuantity = quantity;
  }

  // Moments are nonnegative. Negative slots index the rare large values.
  private Z value(final long v) {
    return v < 0 ? mLarge.get((int) ~v) : Z.valueOf(v);
  }

  private long store(final Z v) {
    if (v.bitLength() < 64) {
      return v.longValue();
    }
    mLarge.add(v);
    return -mLarge.size();
  }

  // Each frontier stores the zeroth, first and second moments of the total
  // spin deficit, indexed backwards from the truncation degree.
  private void add(final long[] dest, final long[] src, final int shift, final int x) {
    for (int j = shift; j < src.length; j += 3) {
      final long a = src[j];
      if (a != 0) {
        final int k = j - shift;
        final long b = src[j + 1];
        final long c = src[j + 2];
        // With x <= 6 the second moment grows by at most a factor of 50.
        if ((a | b | c | dest[k] | dest[k + 1] | dest[k + 2]) >>> 55 == 0) {
          dest[k] += a;
          dest[k + 1] += b + x * a;
          dest[k + 2] += c + 2 * x * b + x * x * a;
        } else {
          dest[k] = store(value(dest[k]).add(value(a)));
          dest[k + 1] = store(value(dest[k + 1]).add(value(b)).add(value(a).multiply(x)));
          dest[k + 2] = store(value(dest[k + 2]).add(value(c)).add(value(b).multiply(2 * x)).add(value(a).multiply(x * x)));
        }
      }
    }
  }

  private long[][] advance(final long[][] states, final int col) {
    final int radix = mQ + 1;
    final int high = states.length / radix;
    final long[][] next = new long[states.length][];
    for (int i = 0; i < states.length; ++i) {
      final long[] src = states[i];
      if (src != null) {
        final int left = col == 0 ? 0 : i % radix;
        final int step = 3 * (2 * mQ - i / high - left);
        final int base = (i % high) * radix;
        for (int x = 0; x <= mQ && step * x < src.length; ++x) {
          final int k = base + x;
          // The first predecessor has zero deficit above the new cell.
          // Any other predecessor increases the minimum energy by
          // u*(2q-right-x) >= 0, where u is the discarded deficit.
          if (next[k] == null) {
            next[k] = new long[src.length - step * x];
          }
          add(next[k], src, step * x, x);
        }
      }
    }
    return next;
  }

  private void accumulate(final Z[] sum, final long[][] states, final int weight, final Quantity quantity) {
    final int n = sum.length - 1;
    final Z[] p = new Z[n + 1];
    final Z[] first = new Z[n + 1];
    final Z[] second = new Z[n + 1];
    Arrays.fill(p, Z.ZERO);
    Arrays.fill(first, Z.ZERO);
    Arrays.fill(second, Z.ZERO);
    for (final long[] row : states) {
      if (row != null) {
        for (int j = 0; j < row.length; j += 3) {
          if (row[j] != 0) {
            final int i = n - j / 3;
            p[i] = p[i].add(value(row[j]));
            first[i] = first[i].add(value(row[j + 1]));
            second[i] = second[i].add(value(row[j + 2]));
          }
        }
      }
    }
    // Logarithmic derivatives in temperature or applied field.
    final Z[] u = new Z[n + 1];
    for (int i = 1; i <= n; ++i) {
      u[i] = p[i].multiply(i);
      for (int j = 1; j < i; ++j) {
        u[i] = u[i].subtract(p[j].multiply(u[i - j]));
        first[i] = first[i].subtract(p[j].multiply(first[i - j]));
        second[i] = second[i].subtract(p[j].multiply(second[i - j]));
      }
      Z value = u[i];
      if (quantity == Quantity.MAGNETIZATION) {
        value = first[i].negate();
      } else if (quantity == Quantity.SUSCEPTIBILITY) {
        value = second[i];
        for (int j = 1; j < i; ++j) {
          value = value.subtract(first[j].multiply(first[i - j]));
        }
      } else if (quantity == Quantity.HEAT) {
        value = u[i].multiply(i);
      }
      sum[i] = sum[i].add(value.multiply(weight));
    }
  }

  // Spread the transfer over successive requests while earlier coefficients are available.
  private void extend(final int remaining) {
    final int step = 2 * mQ - 1;
    if (mSum == null) {
      final int from = mSeries.length - 1;
      mTarget = from < 0 ? 2 * step : from + step;
      if (mThrough > 0 && from >= 5 * step && from < mThrough) {
        mTarget = Math.min(mThrough, 2 * from + step);
      }
      mSum = new Z[mTarget + 1];
      Arrays.fill(mSum, Z.ZERO);
      mWidth = 1;
    }
    final int n = mTarget;
    final long start = System.nanoTime();
    // A connected support spanning width w and height h requires at least
    // w+h-1 sites. For q >= 4 the minimum energy is at least
    // (2q-1)(w+h-1)+1, attained by a monotone path of unit deficits.
    final int span = n / step;
    final int[] weights = {1, -3, 3, -1};
    while (2 * mWidth <= span) {
      final int w = mWidth;
      if (mStates == null) {
        int size = 1;
        for (int j = 0; j < w; ++j) {
          size = Math.multiplyExact(size, mQ + 1);
        }
        mStates = new long[size][];
        mStates[0] = new long[3 * (n + 1)];
        mStates[0][3 * n] = 1;
        mHeight = 0;
      }
      while (mColumn < w) {
        mStates = advance(mStates, mColumn++);
        if (mThrough != 0 && remaining > 0 && System.nanoTime() - start > 1000000000L) {
          return;
        }
      }
      mColumn = 0;
      final int h = ++mHeight;
      // Invert the number (w-i+1)(h-j+1) of embeddings of an i by j box.
      final int k = span - w - h;
      if (h >= w && k < weights.length) {
        accumulate(mSum, mStates, weights[k] * (w == h ? 1 : 2), mQuantity);
      }
      if (k == 0) {
        mStates = null;
        mLarge.clear();
        ++mWidth;
      }
      if (mThrough == 0 && remaining > 0 && (w == span / 2 || (w == span / 2 - 1 && remaining > span - span / 2 && h % 2 == 0))) {
        return;
      }
    }
    final Z[] sum = mSum;
    mSum = null;
    if (mQuantity == Quantity.PARTITION) {
      final Z[] series = new Z[n + 1];
      series[0] = Z.ONE;
      for (int i = 1; i <= n; ++i) {
        Z s = Z.ZERO;
        for (int j = 1; j <= i; ++j) {
          s = s.add(sum[j].multiply(series[i - j]));
        }
        series[i] = s.divide(i);
      }
      mSeries = series;
    } else {
      sum[0] = Z.valueOf(mQ / 2);
      mSeries = sum;
    }
  }

  @Override
  public Z next() {
    final int i = ++mN + (mQuantity == Quantity.SUSCEPTIBILITY || mQuantity == Quantity.HEAT ? 2 * mQ : 0);
    if (mSeries.length == 0) {
      extend(0);
    }
    final int remaining = mSeries.length - i;
    if (remaining == 0 || (mSeries.length - 1 < mThrough && remaining < mSeries.length) || (mThrough == 0 && remaining < 2 * mQ - 1)) {
      extend(remaining);
    }
    return mSeries[i];
  }
}
