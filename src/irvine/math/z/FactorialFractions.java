package irvine.math.z;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import irvine.math.q.Q;

/**
 * Exact operations on factorial-base fractions.
 * @author Gregory Morse
 */
public final class FactorialFractions {

  private FactorialFractions() {
  }

  private static boolean visitReciprocal(final Z n, final Predicate<Z> visit) {
    if (Z.ONE.equals(n)) {
      return visit.test(Z.ONE);
    }
    Z remainder = Z.ONE;
    for (long k = 2; !remainder.isZero(); ++k) {
      final Z[] division = remainder.multiply(k).divideAndRemainder(n);
      if (!visit.test(division[0])) {
        return false;
      }
      remainder = division[1];
    }
    return true;
  }

  /**
   * Digits of 1/n in increasing order of the factorial denominators, including leading zeros.
   * For n=1 the single digit is the integer digit 1.
   * @param n positive denominator
   * @return digit list
   */
  public static List<Z> reciprocalDigits(final Z n) {
    final List<Z> digits = new ArrayList<>();
    visitReciprocal(n, digits::add);
    return digits;
  }

  /**
   * Test whether the reciprocal has only zero and one digits.
   * @param n positive denominator
   * @return whether all digits are binary
   */
  public static boolean binaryReciprocal(final Z n) {
    return visitReciprocal(n, d -> d.compareTo(Z.ONE) <= 0);
  }

  /**
   * Compare the digit sums of an integer and its reciprocal.
   * @param n positive integer
   * @return whether the digit sums agree
   */
  public static boolean equalDigitSums(final Z n) {
    final Z[] remaining = {ZUtils.factorialBaseList(n).stream().reduce(Z.ZERO, Z::add)};
    return visitReciprocal(n, d -> {
      remaining[0] = remaining[0].subtract(d);
      return remaining[0].signum() >= 0;
    }) && remaining[0].isZero();
  }

  /**
   * Test whether the reciprocal digits form a palindrome after leading zeros are discarded.
   * @param n positive denominator
   * @return whether the trimmed list is palindromic
   */
  public static boolean palindromicReciprocal(final Z n) {
    final List<Z> digits = reciprocalDigits(n);
    int left = 0;
    while (digits.get(left).isZero()) {
      ++left;
    }
    for (int right = digits.size() - 1; left < right; --right, ++left) {
      if (!digits.get(left).equals(digits.get(right))) {
        return false;
      }
    }
    return true;
  }

  /**
   * Mirror an integer's digit at k! to the fractional position 1/(k+1)!.
   * @param n nonnegative integer
   * @return mirrored rational number
   */
  public static Q mirrorInteger(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    Z num = Z.ZERO;
    Z den = Z.ONE;
    for (int i = 0; i < digits.size(); ++i) {
      num = num.add(den.multiply(digits.get(i)));
      den = den.multiply(digits.size() - i + 1L);
    }
    return new Q(num, den);
  }

  /**
   * Mirror the fractional digits of 1/n to the integer side.
   * @param n denominator greater than one
   * @return mirrored integer
   */
  public static Z mirrorReciprocal(final Z n) {
    final List<Z> digits = reciprocalDigits(n);
    Z result = Z.ZERO;
    Z factorial = Z.ONE;
    for (int i = 0; i < digits.size(); ++i) {
      result = result.add(factorial.multiply(digits.get(i)));
      factorial = factorial.multiply(i + 2L);
    }
    return result;
  }
}
