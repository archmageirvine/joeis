package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.util.string.StringUtils;

/**
 * A087703 Primes whose digits can be partitioned (into at least two parts) into palindromes containing a palindromic part with at least two digits.
 * @author Sean A. Irvine
 */
public class A087703 extends A000040 {

  private boolean is(final String s, final int parts, final boolean twoDigits) {
    if (s.isEmpty()) {
      return twoDigits && parts > 1;
    }
    for (int k = s.length(); k >= 1; --k) {
      final String prefix = s.substring(0, k);
      if ((k == 1 || prefix.charAt(0) != '0')
        && StringUtils.isPalindrome(prefix)
        && is(s.substring(k), parts + 1, twoDigits | (k > 1))) {
        return true;
      }
    }
    return false;
  }

  private boolean is(final String s) {
    return is(s, 0, false);
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      if (is(p.toString())) {
        return p;
      }
    }
  }
}
