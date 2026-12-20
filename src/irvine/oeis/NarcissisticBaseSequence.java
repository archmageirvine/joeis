package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Numbers narcissistic in a given number of bases, excluding single digits.
 * @author Gregory Morse
 */
public class NarcissisticBaseSequence extends Sequence1 implements DirectSequence {

  private final int mBases;
  private final ArrayList<Z> mTerms = new ArrayList<>();
  private long mStart = 1;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param bases required number of bases, or zero for at least one
   */
  public NarcissisticBaseSequence(final int bases) {
    mBases = bases;
  }

  private void twoDigits(final int[] counts, final long end) {
    // For digits u,v we need u*b + v = u^2 + v^2, so the base is unique.
    for (long u = 1; u * u < end; ++u) {
      final long first = Math.max(2, Functions.SQRT.l(Math.max(0, mStart - u * u)));
      for (long v = first; u * u + v * v < end; ++v) {
        final long n = u * u + v * v;
        if (n >= mStart && (n - v) % u == 0 && (n - v) / u > v) {
          ++counts[(int) (n - mStart)];
        }
      }
    }
  }

  private void longer(final int[] counts, final long end, final int base, final int digits, final long low, final long high) {
    final long[] powers = new long[base];
    final long[] last = new long[base];
    for (int k = 1; k < base; ++k) {
      powers[k] = 1;
      for (int j = 0; j < digits; ++j) {
        powers[k] = Math.multiplyExact(powers[k], k);
      }
      last[k] = powers[k] - k;
    }
    // For each prefix h solve x^digits - x = h*base - sum of powers of digits of h.
    for (long h = low / base; h <= (high - 1) / base; ++h) {
      long t = h * base;
      for (long r = h; r != 0 && t >= 0; r /= base) {
        t -= powers[(int) (r % base)];
      }
      if (t >= 0) {
        // Both 0 and 1 solve the equation when t is zero.
        final int first = t == 0 ? 0 : Arrays.binarySearch(last, t);
        if (first >= 0) {
          for (int x = first; x < base && last[x] == t; ++x) {
            final long n = h * base + x;
            if (n >= mStart && n < end) {
              ++counts[(int) (n - mStart)];
            }
          }
        }
      }
    }
  }

  private void extend() {
    final int[] counts = new int[(int) Math.min(mStart, 1 << 20)];
    final long end = Math.addExact(mStart, counts.length);
    twoDigits(counts, end);
    for (int b = 2; (long) b * b < end; ++b) {
      long low = (long) b * b;
      for (int d = 3; low < end; ++d) {
        final long high = Math.multiplyExact(low, b);
        if (high > mStart) {
          longer(counts, end, b, d, Math.max(low, mStart), Math.min(high, end));
        }
        low = high;
      }
    }
    for (int j = 0; j < counts.length; ++j) {
      if (mBases == 0 ? counts[j] > 0 : counts[j] == mBases) {
        mTerms.add(Z.valueOf(mStart + j));
      }
    }
    mStart = end;
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n - 1);
    while (mTerms.size() <= index) {
      extend();
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
