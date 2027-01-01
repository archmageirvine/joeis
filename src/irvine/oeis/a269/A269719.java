package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.a225.A225902;

/**
 * A269719 Numbers &gt;= 3 whose arithmetic derivative is equal to the sum of some fixed power of their digits.
 * @author Gregory Morse
 */
public class A269719 extends A225902 {

  @Override
  protected boolean accept(final long n, final Z d) {
    if (n < 3) {
      return false;
    }
    final String digits = Long.toString(n);
    if (digits.indexOf('0') < 0 && d.equals(Z.valueOf(digits.length()))) {
      return true;
    }
    for (int power = 1; ; ++power) {
      Z sum = Z.ZERO;
      boolean increasing = false;
      for (long m = n; m > 0; m /= 10) {
        final long digit = m % 10;
        increasing |= digit > 1;
        sum = sum.add(Z.valueOf(digit).pow(power));
      }
      if (!increasing || sum.compareTo(d) >= 0) {
        return sum.equals(d);
      }
    }
  }
}
