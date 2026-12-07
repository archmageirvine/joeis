package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Statistics and digit operations on nonnegative integers in factorial base.
 * @author Gregory Morse
 */
public final class FactorialBaseDigits {

  private FactorialBaseDigits() {
  }

  private static Z fromDigits(final List<Z> digits) {
    Z result = Z.ZERO;
    for (int k = 0; k < digits.size(); ++k) {
      result = result.multiply(digits.size() - k + 1L).add(digits.get(k));
    }
    return result;
  }

  /**
   * Count digits after removing trailing zeros.
   * @param n nonnegative integer
   * @return significant digit count
   */
  public static Z significantLength(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    int end = digits.size();
    while (end > 0 && digits.get(end - 1).isZero()) {
      --end;
    }
    return Z.valueOf(end);
  }

  /**
   * Count consecutive nonzero digits at the right.
   * @param n nonnegative integer
   * @return trailing nonzero digit count
   */
  public static Z trailingNonzero(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    int end = digits.size();
    while (end > 0 && !digits.get(end - 1).isZero()) {
      --end;
    }
    return Z.valueOf(digits.size() - end);
  }

  /**
   * Find the first occurrence of a digit from the right.
   * @param n nonnegative integer
   * @param digit digit to find
   * @return one-based position, or zero if absent
   */
  public static Z rightmost(final Z n, final Z digit) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    final int index = digits.lastIndexOf(digit);
    return index < 0 ? Z.ZERO : Z.valueOf(digits.size() - index);
  }

  /**
   * Shift the factorial-base digits left by one place.
   * @param n nonnegative integer
   * @return shifted value
   */
  public static Z shiftLeft(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    digits.add(Z.ZERO);
    return fromDigits(digits);
  }

  /**
   * Replace each nonzero digit by its complement to the radix.
   * @param n nonnegative integer
   * @return complemented value
   */
  public static Z complement(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    for (int k = 0; k < digits.size(); ++k) {
      final Z d = digits.get(k);
      if (!d.isZero()) {
        digits.set(k, Z.valueOf(digits.size() - k + 1L).subtract(d));
      }
    }
    return fromDigits(digits);
  }

  /**
   * Sort the digits in nonincreasing order.
   * @param n nonnegative integer
   * @return value of the sorted digits
   */
  public static Z sortDescending(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    digits.sort(Comparator.reverseOrder());
    return fromDigits(digits);
  }

  /**
   * Count unequal digits, aligning the two expansions at the right.
   * @param n first integer
   * @param k second integer
   * @return Hamming distance
   */
  public static Z hammingDistance(final long n, final long k) {
    return distance(n, k, true);
  }

  /**
   * Sum the absolute differences of corresponding digits.
   * @param n first integer
   * @param k second integer
   * @return digit distance
   */
  public static Z absoluteDistance(final long n, final long k) {
    return distance(n, k, false);
  }

  private static Z distance(final long n, final long k, final boolean hamming) {
    long a = n;
    long b = k;
    long sum = 0;
    for (long r = 2; a != 0 || b != 0; ++r) {
      final long d = Math.abs(a % r - b % r);
      sum += hamming && d != 0 ? 1 : d;
      a /= r;
      b /= r;
    }
    return Z.valueOf(sum);
  }

  /**
   * Add componentwise modulo each digit's radix.
   * @param n first integer
   * @param k second integer
   * @return sum without carries
   */
  public static Z modularSum(final long n, final long k) {
    final List<Z> a = ZUtils.factorialBaseList(Z.valueOf(n));
    final List<Z> b = ZUtils.factorialBaseList(Z.valueOf(k));
    final List<Z> out = new ArrayList<>();
    for (int i = Math.max(a.size(), b.size()) - 1; i >= 0; --i) {
      out.add(Z.valueOf((digit(a, i) + digit(b, i)) % (i + 2L)));
    }
    return fromDigits(out);
  }

  private static long digit(final List<Z> digits, final int position) {
    return position >= digits.size() ? 0 : digits.get(digits.size() - 1 - position).longValueExact();
  }

  /**
   * Set a digit to zero.
   * @param n integer to modify
   * @param position zero-based position from the right
   * @return value after clearing the digit
   */
  public static Z clearDigit(final long n, final long position) {
    final List<Z> digits = ZUtils.factorialBaseList(Z.valueOf(n));
    if (position >= digits.size()) {
      return Z.valueOf(n);
    }
    digits.set(digits.size() - 1 - (int) position, Z.ZERO);
    return fromDigits(digits);
  }

  /**
   * Shift right after mapping the surviving digits at their original positions.
   * @param n nonnegative integer
   * @param adjust function of a digit and its one-based position from the right
   * @return shifted value
   */
  public static Z shiftRight(final Z n, final BiFunction<Z, Integer, Z> adjust) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    for (int i = 0; i + 1 < digits.size(); ++i) {
      digits.set(i, adjust.apply(digits.get(i), digits.size() - i));
    }
    return fromDigits(digits.subList(0, Math.max(0, digits.size() - 1)));
  }

  /**
   * Weight the digits with alternating factorials.
   * @param n nonnegative integer
   * @param ignoreZeros toggle the sign only after a nonzero digit
   * @return signed value
   */
  public static Z alternating(final Z n, final boolean ignoreZeros) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    boolean negate = false;
    for (int i = digits.size() - 1; i >= 0; --i) {
      final Z d = digits.get(i);
      if (negate) {
        digits.set(i, d.negate());
      }
      if (!ignoreZeros || !d.isZero()) {
        negate = !negate;
      }
    }
    return fromDigits(digits);
  }

  /**
   * Return the product of the factorial-base digits.
   * @param n nonnegative integer
   * @return digit product
   */
  public static Z digitProduct(final Z n) {
    return n.isZero() ? Z.ZERO : ZUtils.factorialBaseList(n).stream().reduce(Z.ONE, Z::multiply);
  }

  /**
   * Return the largest multiplicity of a nonzero digit.
   * @param n nonnegative integer
   * @return maximum multiplicity
   */
  public static Z maxMultiplicity(final Z n) {
    final Map<Z, Integer> counts = new HashMap<>();
    int max = 0;
    for (final Z d : ZUtils.factorialBaseList(n)) {
      if (!d.isZero()) {
        max = Math.max(max, counts.merge(d, 1, Integer::sum));
      }
    }
    return Z.valueOf(max);
  }

  /**
   * Reinterpret the digits in primorial base.
   * @param n nonnegative integer
   * @return primorial-base interpretation
   */
  public static Z reinterpretPrimorial(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    Z result = Z.ZERO;
    for (int i = 0; i < digits.size(); ++i) {
      result = result.multiply(Functions.PRIME.z(digits.size() - i)).add(digits.get(i));
    }
    return result;
  }

  /**
   * Count product-of-digits iterations before the value is at most one.
   * @param n nonnegative integer
   * @return multiplicative persistence
   */
  public static Z persistence(final Z n) {
    long steps = 0;
    for (Z v = n; v.compareTo(Z.ONE) > 0; v = digitProduct(v)) {
      ++steps;
    }
    return Z.valueOf(steps);
  }

  /**
   * Compute the Vandermonde determinant of the digits in their written order.
   * @param n nonnegative integer
   * @return Vandermonde determinant
   */
  public static Z vandermonde(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    Z result = Z.ONE;
    for (int j = 1; j < digits.size(); ++j) {
      for (int i = 0; i < j; ++i) {
        result = result.multiply(digits.get(j).subtract(digits.get(i)));
      }
    }
    return result;
  }

}
