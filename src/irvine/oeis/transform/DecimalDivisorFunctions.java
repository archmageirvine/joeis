package irvine.oeis.transform;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Divisor statistics involving the decimal representation.
 * @author Gregory Morse
 */
public final class DecimalDivisorFunctions {

  private DecimalDivisorFunctions() { }

  /**
   * Test for a decimal palindrome.
   * @param n nonnegative integer
   * @return whether the numeral is palindromic
   */
  public static boolean palindrome(final Z n) {
    return n.equals(Functions.REVERSE.z(n));
  }

  /**
   * Encode the digits appearing in the divisors.
   * @param n positive integer
   * @return ten-bit mask of the used digits
   */
  public static int digitMask(final Z n) {
    int mask = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      for (final char c : d.toString().toCharArray()) {
        mask |= 1 << (c - '0');
      }
    }
    return mask;
  }

  /**
   * Test whether the divisors use at most two digits, one of which is 1.
   * @param n positive integer
   * @param extra known second digit, or -1 if the input uses only 1
   * @return whether the divisors qualify
   */
  public static boolean usesOnlyTwoDigits(final Z n, final int extra) {
    if (extra >= 0) {
      for (int d = 2; d <= 9; ++d) {
        if (d != extra && n.mod(d) == 0) {
          return false;
        }
      }
    }
    return Integer.bitCount(digitMask(n)) <= 2;
  }

  /**
   * Find the smallest divisor appearing as a substring.
   * @param n positive integer
   * @return smallest qualifying divisor
   */
  public static Z smallestSubstring(final long n) {
    final String word = Long.toString(n);
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (word.contains(d.toString())) {
        return d;
      }
    }
    throw new IllegalStateException();
  }

  /**
   * Find the lexicographically greatest decimal divisor.
   * @param n positive integer
   * @return lexicographically greatest divisor
   */
  public static Z greatestWord(final long n) {
    Z best = Z.ONE;
    String word = "1";
    for (final Z d : Jaguar.factor(n).divisors()) {
      final String t = d.toString();
      if (t.compareTo(word) > 0) {
        best = d;
        word = t;
      }
    }
    return best;
  }

  /**
   * Count distinct divisors of nonzero decimal substrings, counting 0 if present.
   * @param n positive integer
   * @return size of the union
   */
  public static Z substringDivisors(final long n) {
    final String word = Long.toString(n);
    final Set<Z> found = new HashSet<>();
    for (int k = 0; k < word.length(); ++k) {
      for (int j = k + 1; j <= word.length(); ++j) {
        final long v = Long.parseLong(word.substring(k, j));
        if (v == 0) {
          found.add(Z.ZERO);
        } else {
          for (final Z d : Jaguar.factor(v).divisors()) {
            found.add(d);
          }
        }
      }
    }
    return Z.valueOf(found.size());
  }

  /**
   * Sum the palindromic divisors.
   * @param n positive integer
   * @return sum
   */
  public static Z palindromicSum(final long n) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (palindrome(d)) {
        sum = sum.add(d);
      }
    }
    return sum;
  }

  /**
   * Concatenate the distinct prime divisors in increasing order.
   * @param n integer greater than one
   * @return concatenation
   */
  public static Z primeWord(final Z n) {
    final StringBuilder sb = new StringBuilder();
    for (final Z q : Jaguar.factor(n).toZArray()) {
      sb.append(q);
    }
    return sb.length() == 0 ? Z.ZERO : new Z(sb.toString());
  }

  /**
   * Test whether the product of digit factorials is divisible by the input.
   * @param n positive integer
   * @return divisibility
   */
  public static boolean factorialDivides(final Z n) {
    Z prod = Z.ONE;
    for (final char c : n.toString().toCharArray()) {
      prod = prod.multiply(Functions.FACTORIAL.z(c - '0'));
    }
    return prod.mod(n).isZero();
  }

  /**
   * Test whether the sum of square divisors is a palindrome greater than 9.
   * @param n positive integer
   * @param includeInput include the input if it is square
   * @return whether the sum qualifies
   */
  public static boolean squareSumPalindrome(final long n, final boolean includeInput) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if ((includeInput || d.longValueExact() != n) && d.isSquare()) {
        sum = sum.add(d);
      }
    }
    return sum.compareTo(Z.TEN) >= 0 && palindrome(sum);
  }

  /**
   * Test whether the decimal representation contains every divisor.
   * @param n positive integer
   * @return whether every divisor occurs
   */
  public static boolean containsAll(final long n) {
    final String word = Long.toString(n);
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!word.contains(d.toString())) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test whether a complementary divisor sum occurs as a substring.
   * @param n positive integer
   * @param reverse reverse the digits of the sum
   * @return whether a sum occurs
   */
  public static boolean containsPairSum(final long n, final boolean reverse) {
    final String word = Long.toString(n);
    final Z value = Z.valueOf(n);
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z sum = d.add(value.divide(d));
      final String digits = sum.toString();
      if (word.contains(reverse ? new StringBuilder(digits).reverse() : digits)) {
        return true;
      }
    }
    return false;
  }

  /**
   * Test for a nonpalindrome with a multidigit palindromic largest proper divisor.
   * @param n integer greater than one
   * @return whether the pair qualifies
   */
  public static boolean largestProperPalindrome(final long n) {
    final Z value = Z.valueOf(n);
    if (palindrome(value)) {
      return false;
    }
    final Z d = value.divide(Jaguar.factor(n).leastPrimeFactor());
    return d.compareTo(Z.TEN) >= 0 && palindrome(d);
  }
}
