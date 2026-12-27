package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;

/**
 * Transforms of ordinary and balanced ternary digit words.
 * @author Gregory Morse
 */
public final class TernaryDigitTransform {

  /** Permutations of the nonzero digits. */
  public enum Order {
    /** Reverse their order. */
    REVERSE,
    /** Shift one position to the right. */
    RIGHT,
    /** Shift one position to the left. */
    LEFT
  }

  private TernaryDigitTransform() {
  }

  private static char[] digits(final long n, final boolean balanced) {
    return (balanced ? BalancedTernaryCode.encode(Z.valueOf(n)).toString(3) : Long.toString(n, 3)).toCharArray();
  }

  private static Z read(final char[] digits, final boolean balanced) {
    final Z n = new Z(new String(digits), 3);
    return balanced ? BalancedTernaryCode.decode(n) : n;
  }

  /**
   * Find the least numeral with the same digit-equality pattern and no leading zero.
   * @param n nonnegative number
   * @param radix numeral base, at most 10
   * @return the least relabeling, with zero retained by convention
   */
  public static Z leastRelabeling(final long n, final int radix) {
    if (n == 0) {
      return Z.ZERO;
    }
    final String s = Long.toString(n, radix);
    final int[] map = new int[radix];
    Arrays.fill(map, -1);
    map[s.charAt(0) - '0'] = 1;
    int next = 0;
    final StringBuilder t = new StringBuilder(s.length());
    for (int k = 0; k < s.length(); ++k) {
      final int d = s.charAt(k) - '0';
      if (map[d] < 0) {
        map[d] = next;
        next = next == 0 ? 2 : next + 1;
      }
      t.append(map[d]);
    }
    return new Z(t, radix);
  }

  /**
   * Replace each nonzero digit by a running product, or invert that operation.
   * @param n number to transform
   * @param balanced interpret digit 2 as -1
   * @param right start at the least significant digit
   * @param inverse take consecutive product ratios instead
   * @return the transformed number
   */
  public static Z products(final long n, final boolean balanced, final boolean right, final boolean inverse) {
    final char[] d = digits(n, balanced);
    int previous = 1;
    for (int k = 0; k < d.length; ++k) {
      final int j = right ? d.length - k - 1 : k;
      final int v = d[j] - '0';
      if (v != 0) {
        final int next = v * previous % 3;
        previous = inverse ? v : next;
        d[j] = (char) ('0' + next);
      }
    }
    return read(d, balanced);
  }

  /**
   * Flip alternating nonzero digits in one scanning direction.
   * @param n number to transform
   * @param right start at the least significant digit
   * @param parity 0 to flip the first digit, 1 to flip the second
   * @return the transformed number
   */
  public static Z alternate(final long n, final boolean right, final int parity) {
    final char[] d = digits(n, false);
    int seen = 0;
    for (int k = 0; k < d.length; ++k) {
      final int j = right ? d.length - 1 - k : k;
      if (d[j] != '0' && (seen++ & 1) == parity) {
        d[j] = d[j] == '1' ? '2' : '1';
      }
    }
    return read(d, false);
  }

  /**
   * Reorder the nonzero digits and leave zeros in place.
   * @param n number to transform
   * @param order reorder operation
   * @return the transformed number
   */
  public static Z reorder(final long n, final Order order) {
    final char[] d = digits(n, false);
    final List<Character> nonzero = new ArrayList<>();
    for (final char c : d) {
      if (c != '0') {
        nonzero.add(c);
      }
    }
    if (order == Order.REVERSE) {
      Collections.reverse(nonzero);
    } else {
      Collections.rotate(nonzero, order == Order.RIGHT ? 1 : -1);
    }
    int j = 0;
    for (int k = 0; k < d.length; ++k) {
      if (d[k] != '0') {
        d[k] = nonzero.get(j++);
      }
    }
    return read(d, false);
  }

  /**
   * Reverse the blocks between occurrences of a separator.
   * @param n number to transform
   * @param balanced use balanced ternary
   * @param separator fixed digit that separates blocks, if not using the leading digit
   * @param leading use the leading digit as separator
   * @return the transformed number
   */
  public static Z reverseBlocks(final long n, final boolean balanced, final char separator, final boolean leading) {
    final char[] d = digits(n, balanced);
    final char fixed = leading ? d[0] : separator;
    int start = 0;
    for (int k = 0; k <= d.length; ++k) {
      if (k == d.length || d[k] == fixed) {
        for (int i = start, j = k - 1; i < j; ++i, --j) {
          final char c = d[i];
          d[i] = d[j];
          d[j] = c;
        }
        start = k + 1;
      }
    }
    return read(d, balanced);
  }

  /**
   * Reverse the order of whole nonzero runs, leaving zero gaps between them.
   * @param n number to transform
   * @return the transformed number
   */
  public static Z reverseRuns(final long n) {
    final String s = Long.toString(n, 3);
    final String[] runs = s.split("0+");
    final String[] gaps = s.split("[12]+", -1);
    final StringBuilder t = new StringBuilder(gaps[0]);
    for (int k = 0; k < runs.length; ++k) {
      t.append(runs[runs.length - 1 - k]).append(gaps[k + 1]);
    }
    return new Z(t, 3);
  }
}
