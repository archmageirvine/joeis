package irvine.oeis.base;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Periodic points of the sum of powers of decimal digits.
 * @author Gregory Morse
 */
public class DigitPowerCycles extends FiniteSequence {

  /** Select fixed points, positive points of period dividing two, all periodic points, or minima of nontrivial cycles. */
  protected enum Selection { FIXED, PAIR, ALL, MIN }

  private static long step(final long n, final long[] powers) {
    long sum = 0;
    for (long m = n; m != 0; m /= 10) {
      sum += powers[(int) (m % 10)];
    }
    return sum;
  }

  private static boolean accept(final long n, final long[] powers, final Selection selection) {
    final long next = step(n, powers);
    if (selection == Selection.FIXED) {
      return next == n;
    }
    if (selection == Selection.PAIR) {
      return n != 0 && step(next, powers) == n;
    }
    if (selection == Selection.MIN && next == n) {
      return false;
    }
    long slow = next;
    long fast = step(next, powers);
    while (slow != n && slow != fast) {
      if (selection == Selection.MIN && slow < n) {
        return false;
      }
      slow = step(slow, powers);
      fast = step(step(fast, powers), powers);
    }
    return slow == n;
  }

  private static void search(final TreeSet<Z> res, final long[] powers, final Selection selection, final int left, final int min, final long sum) {
    if (left == 0) {
      if (accept(sum, powers, selection)) {
        res.add(Z.valueOf(sum));
      }
    } else {
      for (int d = min; d < powers.length; ++d) {
        search(res, powers, selection, left - 1, d, sum + powers[d]);
      }
    }
  }

  private static TreeSet<Z> cycles(final int exponent, final Selection selection) {
    if (exponent < 1 || exponent > 9) {
      throw new IllegalArgumentException();
    }
    final long[] powers = new long[10];
    for (int k = 1; k < powers.length; ++k) {
      powers[k] = Z.valueOf(k).pow(exponent).longValueExact();
    }
    // The largest member of a cycle has at most d digits: its predecessor
    // has no more digits. Enumerate predecessor digit multisets padded with zeros.
    int d = 1;
    for (long limit = 10; limit <= (d + 1) * powers[9]; limit *= 10) {
      ++d;
    }
    final TreeSet<Z> res = new TreeSet<>();
    search(res, powers, selection, d, 0, 0);
    return res;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param exponent power of each digit, from 1 to 9
   * @param selection periodic points to return
   */
  protected DigitPowerCycles(final int offset, final int exponent, final Selection selection) {
    super(offset, FINITE, cycles(exponent, selection));
  }
}
