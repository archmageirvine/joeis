package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a009.A009993;
import irvine.oeis.a009.A009995;

/**
 * Selection from the numbers with strictly increasing or decreasing decimal digits.
 * @author Gregory Morse
 */
public class MonotoneDigitSequence extends FiniteSequence {

  /** Selection by digit length. */
  protected enum Selection {
    /** All matching numbers. */
    ALL,
    /** Least for each length. */
    LEAST,
    /** Greatest for each length. */
    GREATEST
  }

  private static List<Z> select(final boolean increasing, final Predicate<Z> test, final Selection selection) {
    final Sequence source = increasing ? new A009993() : new A009995();
    final List<Z> res = new ArrayList<>();
    int length = 0;
    Z v;
    while ((v = source.next()) != null) {
      if (test.test(v)) {
        final int digits = v.toString().length();
        if (selection == Selection.ALL || length != digits) {
          res.add(v);
          length = digits;
        } else if (selection == Selection.GREATEST) {
          res.set(res.size() - 1, v);
        }
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param increasing true for increasing digits
   * @param test condition on the number
   * @param selection which matching numbers to return
   */
  protected MonotoneDigitSequence(final int offset, final boolean increasing, final Predicate<Z> test, final Selection selection) {
    super(offset, FINITE, select(increasing, test, selection));
  }

  /**
   * Test for a fixed difference between adjacent digits.
   * @param n number to test
   * @param step signed difference from left to right
   * @return whether the digits have the required spacing
   */
  protected static boolean spaced(final Z n, final int step) {
    final String s = n.toString();
    for (int k = 1; k < s.length(); ++k) {
      if (s.charAt(k) - s.charAt(k - 1) != step) {
        return false;
      }
    }
    return true;
  }

  /**
   * Check strict ordering of the digits in a given base.
   * @param n number to test
   * @param base radix
   * @param increasing true for increasing digits
   * @return whether the digits are ordered
   */
  protected static boolean ordered(final Z n, final int base, final boolean increasing) {
    long v = n.longValueExact();
    while (v >= base) {
      final long d = v % base;
      v /= base;
      if (increasing ? v % base >= d : v % base <= d) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test the digits of every divisor.
   * @param n number to test
   * @param increasing true for increasing digits
   * @return whether each divisor has strictly ordered digits
   */
  protected static boolean orderedDivisors(final Z n, final boolean increasing) {
    if (n.isZero()) {
      return false;
    }
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!ordered(d, 10, increasing)) {
        return false;
      }
    }
    return true;
  }
}
