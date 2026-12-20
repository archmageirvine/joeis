package irvine.oeis.a306;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A306155 a(n) &gt; a(n-1) is the smallest number such that a(n)! contains a(n-1)! as a substring, with a(0) = 0.
 * @author Georg Fischer
 */
public class A306155 extends Sequence0 {

  private static final int BASE = 1000000;
  private static final int[] POWERS = {1, 10, 100, 1000, 10000, 100000};
  private int mN = -1;

  private static boolean matches(final int[] digits, final int len, final int start, final String s) {
    if (start >= 6 * len || start < s.length() - 1) {
      return false;
    }
    for (int j = 0, pos = start; j < s.length(); ++j, --pos) {
      if (digits[pos / 6] / POWERS[pos % 6] % 10 != s.charAt(j) - '0') {
        return false;
      }
    }
    return true;
  }

  private void search(final String s) {
    // Every occurrence of at least 11 digits includes an aligned 6-digit
    // block among its first 11 digits. Screen for those blocks first.
    final boolean[] possible = new boolean[BASE];
    for (int j = 0; j < 6; ++j) {
      possible[Integer.parseInt(s.substring(j, j + 6))] = true;
    }
    int[] digits = new int[s.length()];
    int len = 0;
    for (int k = s.length(); k > 0; k -= 6) {
      digits[len++] = Integer.parseInt(s.substring(Math.max(0, k - 6), k));
    }
    while (true) {
      mN = Math.incrementExact(mN);
      long carry = 0;
      for (int i = 0; i < len; ++i) {
        final long v = (long) digits[i] * mN + carry;
        digits[i] = (int) (v % BASE);
        carry = v / BASE;
      }
      while (carry > 0) {
        if (len == digits.length) {
          digits = Arrays.copyOf(digits, Math.multiplyExact(len, 2));
        }
        digits[len++] = (int) (carry % BASE);
        carry /= BASE;
      }
      for (int i = 0; i < len; ++i) {
        if (possible[digits[i]]) {
          for (int j = 0; j < 6; ++j) {
            if (matches(digits, len, 6 * i + 5 + j, s)) {
              return;
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mN < 0) {
      mN = 0;
      return Z.ZERO;
    }
    Z f = Functions.FACTORIAL.z(mN);
    final String s = f.toString();
    if (s.length() < 11) {
      do {
        f = f.multiply(++mN);
      } while (!f.toString().contains(s));
    } else {
      search(s);
    }
    return Z.valueOf(mN);
  }
}
