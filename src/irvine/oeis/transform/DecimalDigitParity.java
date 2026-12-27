package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a196.A196564;

/**
 * Shared transforms involving parity of decimal digits.
 * @author Gregory Morse
 */
public final class DecimalDigitParity {

  private static final A196564 ODD_DIGITS = new A196564();

  private DecimalDigitParity() {
  }

  /**
   * Odd digit count minus even digit count.
   * @param n nonnegative integer
   * @return the excess of odd digits
   */
  public static long countDifference(final Z n) {
    return 2 * ODD_DIGITS.a(n).longValueExact() - n.toString().length();
  }

  /**
   * Sum of odd digits minus sum of even digits.
   * @param n nonnegative integer
   * @return signed difference
   */
  public static long sumDifference(final Z n) {
    return ZUtils.iterate(n, 0L, (s, d, e) -> s + ((d & 1) == 0 ? -d : d));
  }

  /**
   * Concatenate the digit counts in the requested order.
   * @param n nonnegative integer
   * @param first first count (0 even, 1 odd, 2 all)
   * @param second second count
   * @param third third count
   * @return concatenated counts interpreted in base ten
   */
  public static Z describeCounts(final Z n, final int first, final int second, final int third) {
    final int total = n.toString().length();
    final int odd = ODD_DIGITS.a(n).intValueExact();
    final int[] c = {total - odd, odd, total};
    return new Z(Integer.toString(c[first]) + c[second] + c[third]);
  }
}
