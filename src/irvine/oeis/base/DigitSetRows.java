package irvine.oeis.base;

import java.util.TreeSet;
import java.util.function.LongFunction;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.AbstractSequence;
import irvine.util.string.StringUtils;

/**
 * Flattened rows and statistics based on finite sets of digits or substrings.
 * @author Gregory Morse
 */
public class DigitSetRows extends AbstractSequence {

  private final LongFunction<Z[]> mRow;
  private Z[] mCurrent = new Z[0];
  private int mPosition = 0;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param row generator
   */
  protected DigitSetRows(final int offset, final LongFunction<Z[]> row) {
    super(offset);
    mRow = row;
  }

  @Override
  public Z next() {
    while (mPosition == mCurrent.length) {
      mCurrent = mRow.apply(mN++);
      mPosition = 0;
    }
    return mCurrent[mPosition++];
  }

  /**
   * Encode the decimal digits as bits.
   * @param n nonnegative integer
   * @return digit mask
   */
  public static int mask(final Z n) {
    return n.isZero() ? 1 : ZUtils.iterate(n, 0, (m, d, e) -> m | (1 << d));
  }

  /**
   * Sum the digits represented by the mask.
   * @param mask digit mask
   * @return sum
   */
  public static int digitSum(final int mask) {
    int sum = 0;
    for (int d = 0; d < 10; ++d) {
      if ((mask & (1 << d)) != 0) {
        sum += d;
      }
    }
    return sum;
  }

  /**
   * Encode the decimal digits occurring in the prime divisors.
   * @param n positive integer
   * @return digit mask
   */
  public static int primeFactorMask(final long n) {
    int mask = 0;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      mask |= mask(p);
    }
    return mask;
  }

  /**
   * Assemble the digits of a mask in descending order.
   * @param mask digit mask
   * @return number formed
   */
  public static Z descendingMask(final int mask) {
    long v = 0;
    for (int d = 9; d >= 0; --d) {
      if ((mask & (1 << d)) != 0) {
        v = 10 * v + d;
      }
    }
    return Z.valueOf(v);
  }

  /**
   * List the distinct digits in decreasing order.
   * @param n nonnegative integer
   * @return number formed
   */
  public static Z descendingDigits(final long n) {
    return descendingMask(mask(Z.valueOf(n)));
  }

  protected static Z[] digitPowers(final long n) {
    final int digits = mask(Z.valueOf(n));
    final TreeSet<Z> row = new TreeSet<>();
    for (int k = 0; k < 10; ++k) {
      if ((digits & (1 << k)) != 0) {
        for (int j = 0; j < 10; ++j) {
          if ((digits & (1 << j)) != 0) {
            row.add(Z.valueOf(k).pow(j));
          }
        }
      }
    }
    return row.toArray(new Z[0]);
  }

  /**
   * List the palindromic substrings as canonical decimal integers.
   * @param n nonnegative integer
   * @return sorted distinct values
   */
  public static Z[] palindromes(final long n) {
    final String digits = Long.toString(n);
    final TreeSet<Z> result = new TreeSet<>();
    for (int j = 0; j < digits.length(); ++j) {
      for (int k = j + 1; k <= digits.length(); ++k) {
        if (k == j + 1 || digits.charAt(j) != '0') {
          final String word = digits.substring(j, k);
          if (StringUtils.isPalindrome(word)) {
            result.add(new Z(word));
          }
        }
      }
    }
    return result.toArray(new Z[0]);
  }

  /**
   * Test whether every suffix is divisible by its length.
   * @param n positive integer
   * @return whether the suffix tests pass
   */
  public static boolean suffixDivisible(final long n) {
    long place = 10;
    for (long k = 1; place / 10 <= n; ++k, place *= 10) {
      if ((n % place) % k != 0) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test whether the decimal digit parities alternate.
   * @param n positive integer
   * @return whether adjacent digits have different parity
   */
  public static boolean alternatingParity(final long n) {
    long v = n;
    while (v >= 10) {
      if (((v ^ (v / 10)) & 1) == 0) {
        return false;
      }
      v /= 10;
    }
    return true;
  }

  /**
   * Test whether a longest binary palindromic substring has zero endpoints.
   * @param n positive integer
   * @return whether a longest such substring has zero endpoints
   */
  public static boolean longestBinaryZero(final long n) {
    final String digits = Long.toBinaryString(n);
    for (int size = digits.length(); size > 0; --size) {
      boolean any = false;
      for (int j = 0; j + size <= digits.length(); ++j) {
        if (StringUtils.isPalindrome(digits.substring(j, j + size))) {
          if (digits.charAt(j) == '0') {
            return true;
          }
          any = true;
        }
      }
      if (any) {
        return false;
      }
    }
    return false;
  }

  /**
   * Test divisibility by at least two distinct digits greater than one.
   * @param n value
   * @return whether the digit condition holds
   */
  public static boolean divisibleByTwoDigits(final Z n) {
    final int mask = mask(n);
    int count = 0;
    for (int d = 2; d < 10; ++d) {
      if ((mask & (1 << d)) != 0 && n.mod(d) == 0 && ++count == 2) {
        return true;
      }
    }
    return false;
  }

  /**
   * Sum the powers of digits to their multiplicities.
   * @param n positive integer
   * @return sum
   */
  public static Z multiplicityPowers(final long n) {
    final int[] counts = ZUtils.digitCounts(n);
    Z sum = Z.ZERO;
    for (int d = 0; d < counts.length; ++d) {
      if (counts[d] > 0) {
        sum = sum.add(Z.valueOf(d).pow(counts[d]));
      }
    }
    return sum;
  }

  /**
   * Tally digits in order of first appearance.
   * @param n nonnegative integer
   * @return concatenated digit-count blocks
   */
  public static Z tally(final long n) {
    final int[] counts = ZUtils.digitCounts(n);
    final StringBuilder result = new StringBuilder();
    for (final char c : Long.toString(n).toCharArray()) {
      final int d = c - '0';
      if (counts[d] != 0) {
        result.append(d).append(counts[d]);
        counts[d] = 0;
      }
    }
    return new Z(result);
  }
}
