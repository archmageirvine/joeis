package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.a214.A214437;

/**
 * A158240 Smallest number made up of n consecutive digits such that every k-digit substring (k &lt;= n) taken from the left is divisible by k (k=1..n).
 * @author Georg Fischer
 */
public class A158240 extends A214437 {

  private static boolean consecutive(final Z n) {
    final String s = n.toString();
    int mask = 0;
    for (int k = 0; k < s.length(); ++k) {
      mask |= 1 << (s.charAt(k) - '0');
    }
    return Integer.bitCount(mask) == s.length() && (mask >> Integer.numberOfTrailingZeros(mask)) == (1 << s.length()) - 1;
  }

  /** Construct the sequence. */
  public A158240() {
    super(A158240::consecutive);
  }
}
