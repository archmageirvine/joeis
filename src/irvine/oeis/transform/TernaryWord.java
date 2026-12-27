package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;

/**
 * Component and prefix operations on ternary words.
 * @author Gregory Morse
 */
public final class TernaryWord {

  private TernaryWord() { }

  /**
   * Return ordinary or encoded balanced trits.
   * @param n value
   * @param balanced use balanced ternary
   * @return digit word
   */
  public static String digits(final long n, final boolean balanced) {
    return (balanced ? BalancedTernaryCode.encode(Z.valueOf(n)) : Z.valueOf(n)).toString(3);
  }

  private static Z decode(final Z code, final boolean balanced) {
    return balanced ? BalancedTernaryCode.decode(code) : code;
  }

  /**
   * Apply a carry-free binary operation.
   * @param n first operand
   * @param k second operand
   * @param mode 0 for negative sum, 1 for balanced product, 2 for balanced sum
   * @return result
   */
  public static Z component(final long n, final long k, final int mode) {
    final String u = digits(n, mode != 0);
    final String v = digits(k, mode != 0);
    Z code = Z.ZERO;
    Z w = Z.ONE;
    for (int i = 1; i <= Math.max(u.length(), v.length()); ++i) {
      final int a = i <= u.length() ? u.charAt(u.length() - i) - '0' : 0;
      final int b = i <= v.length() ? v.charAt(v.length() - i) - '0' : 0;
      final int d = mode == 1 ? a * b % 3 : mode == 2 ? (a + b) % 3 : (6 - a - b) % 3;
      code = code.add(w.multiply(d));
      w = w.multiply(3);
    }
    return decode(code, mode != 0);
  }

  /**
   * Read the left edge of the negative-sum reduction triangle.
   * @param n initial digit word
   * @param balanced use balanced ternary
   * @return left edge
   */
  public static Z edge(final long n, final boolean balanced) {
    final char[] row = digits(n, balanced).toCharArray();
    Z code = Z.ZERO;
    for (int k = row.length; k > 0; --k) {
      code = code.multiply(3).add(row[0] - '0');
      for (int j = 0; j + 1 < k; ++j) {
        row[j] = (char) ('0' + (6 - (row[j] - '0') - (row[j + 1] - '0')) % 3);
      }
    }
    return decode(code, balanced);
  }

  /**
   * Take modular prefix sums or consecutive differences.
   * @param n balanced ternary input
   * @param inverse take differences
   * @return transformed input
   */
  public static Z prefixSum(final long n, final boolean inverse) {
    Z code = Z.ZERO;
    int previous = 0;
    for (final char c : digits(n, true).toCharArray()) {
      final int d = c - '0';
      final int next = (d + (inverse ? 3 - previous : previous)) % 3;
      code = code.multiply(3).add(next);
      previous = inverse ? d : next;
    }
    return decode(code, true);
  }

  /**
   * Return a binary mask of selected digits.
   * @param n balanced ternary input
   * @param digit encoded trit, or -1 for nonzero trits
   * @return mask
   */
  public static Z mask(final long n, final int digit) {
    if (n == 0) {
      return Z.ZERO;
    }
    Z res = Z.ZERO;
    for (final char c : digits(n, true).toCharArray()) {
      res = res.multiply2().add((digit < 0 ? c != '0' : c == '0' + digit) ? 1 : 0);
    }
    return res;
  }

  /**
   * Count runs of equal digits.
   * @param n balanced ternary input
   * @return run count
   */
  public static int runs(final long n) {
    if (n == 0) {
      return 0;
    }
    int count = 0;
    char previous = ' ';
    for (final char c : digits(n, true).toCharArray()) {
      if (c != previous) {
        ++count;
        previous = c;
      }
    }
    return count;
  }

  /**
   * Test for absence of adjacent nonzero trits.
   * @param n balanced ternary input
   * @return whether the nonzero trits are separated
   */
  public static boolean separated(final long n) {
    boolean nonzero = false;
    for (final char c : digits(n, true).toCharArray()) {
      if (c != '0' && nonzero) {
        return false;
      }
      nonzero = c != '0';
    }
    return true;
  }

  /**
   * Unrank positive words with adjacent trits unequal.
   * @param n index, with 0 mapped to 0
   * @return n-th word
   */
  public static Z distinctNeighbors(final long n) {
    if (n == 0) {
      return Z.ZERO;
    }
    Z res = Z.ONE;
    int previous = 1;
    for (long bit = Long.highestOneBit(n) >>> 1; bit != 0; bit >>>= 1) {
      final int choice = (n & bit) == 0 ? -1 : 0;
      previous = choice < previous ? choice : choice + 1;
      res = res.multiply(3).add(previous);
    }
    return res;
  }

  /**
   * Return the reflected ternary Gray code for an index.
   * @param n index
   * @param balanced interpret digits as 0, -1, 1
   * @return value of the code
   */
  public static Z gray(final long n, final boolean balanced) {
    Z code = Z.ZERO;
    boolean reverse = false;
    for (final char c : digits(n, false).toCharArray()) {
      final int d = reverse ? '2' - c : c - '0';
      code = code.multiply(3).add(d);
      if (d == 1) {
        reverse = !reverse;
      }
    }
    return balanced ? decode(code, true).negate() : code;
  }

  /**
   * Find the next or previous integer with the same balanced digit sum.
   * @param n input
   * @param direction 1 for successor, -1 for predecessor
   * @return neighbor
   */
  public static Z sameSumNeighbor(final long n, final int direction) {
    final String word = "00" + digits(n, true);
    final int[] d = new int[word.length()];
    for (int k = 0; k < d.length; ++k) {
      final char c = word.charAt(k);
      d[k] = c == '2' ? -1 : c - '0';
    }
    int tail = 0;
    for (int k = d.length - 1; k >= 0; --k) {
      final int remaining = d.length - k - 1;
      for (int v = d[k] + direction; v >= -1 && v <= 1; v += direction) {
        int need = tail + d[k] - v;
        if (Math.abs(need) <= remaining) {
          Z res = Z.ZERO;
          for (int j = 0; j < k; ++j) {
            res = res.multiply(3).add(d[j]);
          }
          res = res.multiply(3).add(v);
          for (int j = remaining - 1; j >= 0; --j) {
            final int t = direction > 0 ? Math.max(-1, need - j) : Math.min(1, need + j);
            res = res.multiply(3).add(t);
            need -= t;
          }
          return res;
        }
      }
      tail += d[k];
    }
    throw new IllegalStateException();
  }
}
