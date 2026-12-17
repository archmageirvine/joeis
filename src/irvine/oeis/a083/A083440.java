package irvine.oeis.a083;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A083440 Smallest n-digit palindrome with a digit sum of n.
 * @author Sean A. Irvine
 */
public class A083440 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    // Reserve the outer ones, then fill the least significant pairs first.
    final char[] digits = new char[mN];
    Arrays.fill(digits, '0');
    digits[0] = '1';
    digits[mN - 1] = '1';
    int remaining = mN - 2;
    if ((mN & 1) != 0) {
      final int center = Math.min(9, remaining);
      digits[mN / 2] += center;
      remaining -= center;
    }
    for (int k = mN / 2 - 1; remaining > 0; --k) {
      final int d = Math.min(9, remaining / 2);
      digits[k] += d;
      digits[mN - 1 - k] += d;
      remaining -= 2 * d;
    }
    return new Z(new String(digits));
  }
}
