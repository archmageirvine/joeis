package irvine.oeis.base;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Shared decimal and binary digit edits.
 * @author Gregory Morse
 */
public final class DigitEdits {

  private DigitEdits() { }

  /**
   * Interpret a decimal word, treating the empty word as zero.
   * @param s decimal word
   * @return value
   */
  public static Z number(final CharSequence s) {
    return s.length() == 0 ? Z.ZERO : new Z(s);
  }

  /**
   * Interpret a word after dropping its first digit.
   * @param s nonempty decimal word
   * @return remaining value
   */
  public static Z dropFirst(final String s) {
    return number(s.substring(1));
  }

  /**
   * Apply a replacement to each digit character independently.
   * @param n nonnegative input
   * @param operation replacement of one character
   * @return value of the result
   */
  public static Z edit(final long n, final IntUnaryOperator operation) {
    final StringBuilder s = new StringBuilder(Long.toString(n));
    for (int k = 0; k < s.length(); ++k) {
      s.setCharAt(k, (char) operation.applyAsInt(s.charAt(k)));
    }
    return number(s);
  }

  /**
   * Substitute decimal strings for individual input digits.
   * @param n input
   * @param operation substitution by digit value
   * @return value of the resulting word
   */
  public static Z mapDecimal(final long n, final IntFunction<String> operation) {
    final StringBuilder result = new StringBuilder();
    for (final char c : Long.toString(n).toCharArray()) {
      result.append(operation.apply(c - '0'));
    }
    return number(result);
  }

  /**
   * Check for a prime decimal digit.
   * @param c digit character
   * @return true for 2, 3, 5 or 7
   */
  public static boolean isPrimeDigit(final int c) {
    return c == '2' || c == '3' || c == '5' || c == '7';
  }

  /**
   * Aggregate deletions of one digit or contiguous words.
   * @param n nonnegative input
   * @param mode 0 for sum of deletion values, 1 for remainders, 2 for deleted-word products
   * @return aggregate
   */
  public static Z deletionSum(final long n, final int mode) {
    final String s = Long.toString(n);
    Z result = Z.ZERO;
    for (int j = 0; j < s.length(); ++j) {
      for (int k = j + 1; k <= (mode == 2 ? s.length() : j + 1); ++k) {
        final Z left = number(s.substring(0, j) + s.substring(k));
        if (mode == 2) {
          result = result.add(left.multiply(number(s.substring(j, k))));
        } else if (mode == 0) {
          result = result.add(left);
        } else if (!left.isZero()) {
          result = result.add(Z.valueOf(n).mod(left));
        }
      }
    }
    return result;
  }

  /**
   * Move the first decimal digit to the end.
   * @param n nonnegative integer
   * @return rotated number
   */
  public static Z rotateFirst(final long n) {
    final String s = Long.toString(n);
    return number(s.substring(1) + s.charAt(0));
  }

  /**
   * Count decimal digits in ascending or descending digit order.
   * @param n nonnegative integer
   * @param reverse whether to count 9 first
   * @return concatenated digit counts
   */
  public static Z digitTally(final long n, final boolean reverse) {
    final int[] digits = ZUtils.digitCounts(n);
    final StringBuilder result = new StringBuilder();
    for (int k = 0; k < 10; ++k) {
      result.append(digits[reverse ? 9 - k : k]);
    }
    return number(result);
  }

  /**
   * Read digits alternately from the left and right of the original word.
   * @param n input
   * @return assembled number
   */
  public static Z interleaveReverse(final long n) {
    final String s = Long.toString(n);
    final StringBuilder result = new StringBuilder();
    for (int k = 0; k < s.length(); ++k) {
      result.append(s.charAt(k)).append(s.charAt(s.length() - 1 - k));
    }
    return number(result);
  }

  /**
   * Keep the first and last digits.
   * @param n nonnegative input
   * @return concatenated end digits
   */
  public static Z endDigits(final Z n) {
    final String s = n.toString();
    return s.length() == 1 ? n : number(String.valueOf(s.charAt(0)) + s.charAt(s.length() - 1));
  }

  /**
   * Count distinct nonempty binary words after deleting one or more zeros.
   * @param n nonnegative input
   * @return count
   */
  public static Z binaryZeroDeletions(final long n) {
    if (n == 0) {
      return Z.ZERO;
    }
    final String bits = Long.toBinaryString(n);
    Z product = Z.ONE;
    int zeros = 0;
    for (int k = 0; k < bits.length(); ++k) {
      if (bits.charAt(k) == '0') {
        ++zeros;
      } else {
        product = product.multiply(zeros + 1);
        zeros = 0;
      }
    }
    return product.multiply(zeros + 1).subtract(1);
  }

  /**
   * Find the least binary rotation.
   * @param n nonnegative input
   * @return least rotation as an integer
   */
  public static Z minRotation(final long n) {
    final String s = Long.toBinaryString(n);
    final String t = s + s;
    String best = s;
    for (int k = 1; k < s.length(); ++k) {
      final String u = t.substring(k, k + s.length());
      if (u.compareTo(best) < 0) {
        best = u;
      }
    }
    return new Z(best, 2);
  }

  /**
   * Sort all digits occurring in the integers from 0 to n.
   * @param n last integer
   * @return sorted row
   */
  public static Z[] sortedInitialDigits(final long n) {
    final int[] tally = new int[10];
    for (long k = 0; k <= n; ++k) {
      final int[] c = ZUtils.digitCounts(k);
      for (int d = 0; d < c.length; ++d) {
        tally[d] += c[d];
      }
    }
    final Z[] row = new Z[Arrays.stream(tally).sum()];
    int pos = 0;
    for (int d = 0; d < tally.length; ++d) {
      Arrays.fill(row, pos, pos + tally[d], Z.valueOf(d));
      pos += tally[d];
    }
    return row;
  }

  /**
   * Keep the differing bits from the larger concatenation.
   * @param n last integer
   * @return remaining bits as an integer
   */
  public static Z binaryConcatenationDifference(final long n) {
    final StringBuilder up = new StringBuilder();
    final StringBuilder down = new StringBuilder();
    for (long k = 1; k <= n; ++k) {
      up.append(Long.toBinaryString(k));
      down.append(Long.toBinaryString(n + 1 - k));
    }
    final String asc = up.toString();
    final String desc = down.toString();
    final StringBuilder out = new StringBuilder();
    final CharSequence large = asc.compareTo(desc) >= 0 ? asc : desc;
    for (int k = 0; k < up.length(); ++k) {
      if (up.charAt(k) != down.charAt(k)) {
        out.append(large.charAt(k));
      }
    }
    return out.length() == 0 ? Z.ZERO : new Z(out, 2);
  }

  /**
   * Count primes obtained by replacing one base-b digit.
   * @param n nonnegative input
   * @param base radix
   * @return number of prime replacements
   */
  public static Z primeReplacements(final long n, final int base) {
    int count = 0;
    final Z value = Z.valueOf(n);
    Z place = Z.ONE;
    long q = n;
    do {
      final long original = q % base;
      for (int d = 0; d < base; ++d) {
        if (d != original && value.add(place.multiply(d - original)).isPrime()) {
          ++count;
        }
      }
      place = place.multiply(base);
      q /= base;
    } while (q != 0);
    return Z.valueOf(count);
  }

  /**
   * List prefixes or suffixes, shortest first.
   * @param n nonnegative value
   * @param first whether to take prefixes
   * @return row of edited values
   */
  public static Z[] endRows(final long n, final boolean first) {
    final String s = Long.toString(n);
    final Z[] row = new Z[s.length()];
    for (int k = 1; k <= s.length(); ++k) {
      row[k - 1] = number(first ? s.substring(0, k) : s.substring(s.length() - k));
    }
    return row;
  }

  /**
   * Replace the second half of a decimal word with the reverse of the first.
   * @param n input
   * @return reflected value
   */
  public static Z mirrorFirst(final long n) {
    final String s = Long.toString(n);
    return number(s.substring(0, (s.length() + 1) / 2) + new StringBuilder(s.substring(0, s.length() / 2)).reverse());
  }

  /**
   * Remove the rightmost copy of the least digit.
   * @param n input
   * @return remaining value
   */
  public static Z removeRightmostMinimum(final long n) {
    final String s = Long.toString(n);
    final int k = s.lastIndexOf((char) ('0' + Functions.DIGIT_MIN.i(10, n)));
    return number(s.substring(0, k) + s.substring(k + 1));
  }

  /**
   * Remove all occurrences of the least digit.
   * @param n input
   * @return remaining value
   */
  public static Z removeAllOfMinimum(final long n) {
    return number(Long.toString(n).replace(Long.toString(Functions.DIGIT_MIN.l(10, n)), ""));
  }

  /**
   * Move by each digit's value, cyclically selecting its replacement.
   * @param n input
   * @param right whether to move right
   * @return replaced value
   */
  public static Z circularSubstitution(final long n, final boolean right) {
    final String s = Long.toString(n);
    final StringBuilder result = new StringBuilder(s.length());
    for (int k = 0; k < s.length(); ++k) {
      final int d = s.charAt(k) - '0';
      result.append(s.charAt(Math.floorMod(right ? k + d : k - d, s.length())));
    }
    return number(result);
  }

  /**
   * Sort the digits with zeros last.
   * @param n input
   * @return sorted value
   */
  public static Z sortZeroLast(final long n) {
    final char[] chars = Long.toString(n).toCharArray();
    Arrays.sort(chars);
    int k = 0;
    while (k < chars.length && chars[k] == '0') {
      ++k;
    }
    return number(new String(chars, k, chars.length - k) + "0".repeat(k));
  }

  /**
   * Renumber digits 1 through 9 and then 0 by first appearance.
   * @param n input
   * @return renumbered value
   */
  public static Z renumber(final long n) {
    final int[] digits = new int[10];
    final StringBuilder result = new StringBuilder();
    int next = 0;
    for (final char c : Long.toString(n).toCharArray()) {
      final int d = c - '0';
      if (digits[d] == 0) {
        digits[d] = ++next;
      }
      result.append(digits[d] % 10);
    }
    return number(result);
  }

  /**
   * Append the digit sum and remove the first digit if it appears in the sum.
   * @param n input
   * @return transformed value
   */
  public static Z dropFirstDigitIfInSum(final long n) {
    final String sum = Long.toString(Functions.DIGIT_SUM.l(10, n));
    final String s = Long.toString(n) + sum;
    final String first = s.substring(0, 1);
    final String t = sum.contains(first) ? s.replace(first, "") : s;
    final Z result = number(t);
    return t.startsWith("0") ? result.negate() : result;
  }

  /**
   * Remove all copies of one digit to obtain an extremal value.
   * @param n input
   * @param greatest whether to maximize
   * @return extremum
   */
  public static Z extremeDigitRemoval(final long n, final boolean greatest) {
    final String s = Long.toString(n);
    Z best = null;
    for (final char c : s.toCharArray()) {
      final Z value = number(s.replace(String.valueOf(c), ""));
      if (best == null || (greatest ? value.compareTo(best) > 0 : value.compareTo(best) < 0)) {
        best = value;
      }
    }
    return best;
  }

  /**
   * Generate all numbers of a given interior width whose middle is the sum of powers of the ends.
   * @param width number of interior digits
   * @param exponent common exponent
   * @return sorted row
   */
  public static Z[] endPowerRows(final long width, final int exponent) {
    final Z interiorLimit = Z.TEN.pow(width);
    final Set<Z> result = new TreeSet<>();
    for (int a = 1; a < 10; ++a) {
      for (int b = 0; b < 10; ++b) {
        final Z middle = Z.valueOf(a).pow(exponent).add(Z.valueOf(b).pow(exponent));
        if (middle.compareTo(interiorLimit) < 0) {
          result.add(interiorLimit.multiply(a).add(middle).multiply(10).add(b));
        }
      }
    }
    return result.toArray(new Z[0]);
  }

  /**
   * Count simultaneous digit increments until one digit remains.
   * @param n nonnegative input
   * @return step count
   */
  public static Z increaseDigits(final long n) {
    String current = Long.toString(n);
    long steps = 0;
    while (current.length() > 1) {
      final char[] next = current.toCharArray();
      for (int k = 0; k < next.length; ++k) {
        next[k] = next[k] == '9' ? '0' : (char) (next[k] + 1);
      }
      int j = 0;
      while (j + 1 < next.length && next[j] == '0') {
        ++j;
      }
      current = new String(next, j, next.length - j);
      ++steps;
    }
    return Z.valueOf(steps);
  }
}
