package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001359;
import irvine.oeis.a196.A196564;

/**
 * A158314 Consider a twin prime pair (p, q=p+2) such that the number of prime digits in p is equal to the number of odd digits in q; sequence lists values of p.
 * @author Gregory Morse
 */
public class A158314 extends FilterSequence {

  private static final A196564 ODD_DIGITS = new A196564();

  /**
   * Count decimal digits among 2, 3, 5 and 7.
   * @param n number to inspect
   * @return count of prime digits
   */
  public static long primeDigits(final Z n) {
    final int[] digits = ZUtils.digitCounts(n);
    return (long) digits[2] + digits[3] + digits[5] + digits[7];
  }

  /** Construct the sequence. */
  public A158314() {
    super(1, new A001359(), p -> ODD_DIGITS.a(p.add(2)).compareTo(primeDigits(p)) == 0);
  }
}
