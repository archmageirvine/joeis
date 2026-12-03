package irvine.oeis.base;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Count distinct products of two integers with the same specified last digit, by product length.
 * @author Gregory Morse
 */
public class LastDigitProductCountSequence extends Sequence1 {

  // The quotient tables have a fixed storage budget. Larger cases use a divisor scan.
  private static final Z QUOTIENT_LIMIT = Z.ONE.shiftLeft(50);
  private static final int E1 = 1;
  private static final int E2 = 8;
  private static final int E3 = 64;
  private static final int UNION_SIX = 10;
  private static final int UNION_NINE = 11;
  private static final Map<Long, long[]> CACHE = new HashMap<>();

  private final int mFirst;
  private final int mSecond;
  private final boolean mAll;
  private Z mLower = Z.ONE;
  private Z mPrevious = Z.ZERO;

  /**
   * Count products for one common terminal digit.
   * @param digit the digit, one of 1, 3, 4, 6, 7, and 8
   */
  public LastDigitProductCountSequence(final int digit) {
    this(digit, -1, false);
  }

  /**
   * Count the union or intersection of two factorization conditions.
   * @param first first common digit
   * @param second second common digit, or -1 for no second digit
   * @param all require both factorizations
   */
  public LastDigitProductCountSequence(final int first, final int second, final boolean all) {
    mFirst = first;
    mSecond = second;
    mAll = all;
  }

  private static final class Census {
    // All non-full divisor-residue sets, with unit products represented using powers of 3.
    private static final int[] MASKS = {1, 5, 5, 3, 9, 7, 11, 13};
    private static final int[] RESIDUES = {0, 0, 2, 1, 3, 2, 0, 2};
    private static final int[] QUOTAS = {0, 0, 0, E1, E3, 2 * E1, E1 + E3, 2 * E3};

    private final long mLimit;
    private final DecimalPrimeCounts mCounts;
    private final int[] mPrimes;
    private final Map<Long, long[]> mBad = new HashMap<>();

    private Census(final long limit) {
      mLimit = limit;
      mCounts = new DecimalPrimeCounts(limit);
      mPrimes = mCounts.primes();
    }

    private static int unit(final int e) {
      return 1 << (3 * (e - 1));
    }

    private long restricted(final long x, final int start, final int quota, final boolean allowOne, final boolean parity) {
      final int lower = start == 0 ? 1 : mPrimes[start - 1];
      if (x <= lower) {
        return quota == 0 ? 1 : 0;
      }
      long count = 0;
      if (quota == 0) {
        if (!allowOne) {
          return 1;
        }
        count = 1 + mCounts.count(x, 0) - mCounts.count(lower, 0);
      } else if (parity) {
        count = mCounts.count(x, 2) - mCounts.count(lower, 2);
      } else {
        for (int e = 1; e <= 3; ++e) {
          if (quota == unit(e)) {
            count = mCounts.count(x, e) - mCounts.count(lower, e);
            if (!allowOne) {
              return count;
            }
          }
        }
      }
      // The empty product and the single primes are already included.
      for (int j = start; j < mPrimes.length; ++j) {
        final int p = mPrimes[j];
        if ((long) p * p > x) {
          break;
        }
        final int e = DecimalPrimeCounts.exponent(p % 10);
        if (e == 0 && !allowOne || parity && e != 0 && e != 2) {
          continue;
        }
        final int max = e == 0 || parity ? Integer.MAX_VALUE : (quota / unit(e)) & 7;
        long rest = x / p;
        for (int power = 1; rest > 0 && power <= max; ++power, rest /= p) {
          final int need = e == 0 ? quota : parity ? quota ^ (power & 1) : quota - power * unit(e);
          count += restricted(rest, j + 1, need, allowOne, parity);
          if (power == 1 && need == 0) {
            --count;
          }
        }
      }
      return count;
    }

    private long badClass(final long x, final int which, final long[] values) {
      if (values[which] < 0) {
        if (which == 1) {
          values[which] = restricted(x, 0, 0, true, true) - badClass(x, 0, values);
        } else if (which == 2) {
          values[which] = restricted(x, 0, 1, true, true);
        } else {
          values[which] = restricted(x, 0, QUOTAS[which], true, false);
        }
      }
      return values[which];
    }

    private long misses(final long x, final int residue, final int wanted) {
      if (x == 0 || wanted == 15) {
        return 0;
      }
      final long[] values = mBad.computeIfAbsent(x, k -> {
        final long[] a = new long[MASKS.length];
        Arrays.fill(a, -1);
        return a;
      });
      long count = 0;
      for (int k = 0; k < MASKS.length; ++k) {
        if (RESIDUES[k] == residue && (MASKS[k] & wanted) == 0) {
          count += badClass(x, k, values);
        }
      }
      return count;
    }

    private long endingInOne() {
      // The excluded products are 1 and the minimal zero-sum sequences modulo 4.
      long excluded = 1 + mCounts.count(mLimit, 0);
      for (final int code : new int[] {E1 + E3, 2 * E2, 2 * E1 + E2, 2 * E3 + E2, 4 * E1, 4 * E3}) {
        excluded += restricted(mLimit, 0, code, false, false);
      }
      return (mLimit + 9) / 10 - excluded;
    }

    private static int wanted(final int digit, final int twos) {
      final int e = DecimalPrimeCounts.exponent(digit);
      if (twos == 0) {
        return 1 << e;
      }
      int mask = 0;
      for (int j = 1; j < twos; ++j) {
        mask |= 1 << ((e - 3 * j) & 3);
      }
      return mask;
    }

    private long count(final int first, final int second) {
      final int last = first * first % 10;
      final int residue = 2 * DecimalPrimeCounts.exponent(first);
      if ((last & 1) == 1) {
        final int mask = wanted(first, 0) | (second < 0 ? 0 : wanted(second, 0));
        return (mLimit + 10 - last) / 10 - misses(mLimit, residue & 3, mask);
      }
      // A product of two even factors is divisible by 4, so it lies in one residue modulo 20.
      long count = (mLimit + (last == 4 ? 16 : 4)) / 20;
      // With five or more twos, the possible powers of 2 in a factor cover all four residues.
      for (int t = 2; t <= 4; ++t) {
        final int mask = wanted(first, t) | (second < 0 ? 0 : wanted(second, t));
        count -= misses(mLimit >> t, (residue - 3 * t) & 3, mask);
      }
      return count;
    }

    private long[] counts() {
      final long[] result = new long[12];
      result[1] = endingInOne();
      for (final int d : new int[] {3, 4, 6, 7, 8}) {
        result[d] = count(d, -1);
      }
      result[UNION_SIX] = count(4, 6);
      result[UNION_NINE] = count(3, 7);
      return result;
    }
  }

  private static synchronized long[] counts(final long limit) {
    return CACHE.computeIfAbsent(limit, k -> new Census(k).counts());
  }

  @Override
  public Z next() {
    final Z limit = mLower.multiply(10);
    final Z total;
    if (limit.compareTo(QUOTIENT_LIMIT) <= 0) {
      final long[] table = counts(limit.longValueExact() - 1);
      if (mSecond < 0) {
        total = Z.valueOf(table[mFirst]);
      } else {
        final long union = table[mFirst * mFirst % 10 == 6 ? UNION_SIX : UNION_NINE];
        total = Z.valueOf(mAll ? table[mFirst] + table[mSecond] - union : union);
      }
    } else {
      final int[] digits = mSecond < 0 ? new int[] {mFirst} : new int[] {mFirst, mSecond};
      final int last = mFirst * mFirst % 10;
      Z sum = mPrevious;
      for (Z k = mLower.add(last); k.compareTo(limit) < 0; k = k.add(10)) {
        if (LastDigitProductSequence.matches(k, mAll, digits)) {
          sum = sum.add(1);
        }
      }
      total = sum;
    }
    final Z result = total.subtract(mPrevious);
    mPrevious = total;
    mLower = limit;
    return result;
  }
}
