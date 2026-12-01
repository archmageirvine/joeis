package irvine.oeis.a040;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A040115 Concatenate absolute values of differences between adjacent digits of n.
 * @author Sean A. Irvine
 */
public class A040115 extends Sequence0 implements DirectSequence {

  private long mN = -1;

  @Override
  public Z next() {
    return a(++mN);
  }

  @Override
  public Z a(final Z n) {
    if (n.compareTo(Z.TEN) < 0) {
      return Z.ZERO;
    }
    final String s = n.toString();
    Z v = Z.ZERO;
    for (int m = 1; m < s.length(); ++m) {
      v = v.multiply(10).add(Math.abs(s.charAt(m) - s.charAt(m - 1)));
    }
    return v;
  }

  @Override
  public Z a(final long n) {
    if (n < 10) {
      return Z.ZERO;
    }
    final String s = String.valueOf(n);
    long v = 0;
    for (int m = 1; m < s.length(); ++m) {
      v *= 10;
      v += Math.abs(s.charAt(m) - s.charAt(m - 1));
    }
    return Z.valueOf(v);
  }
}
