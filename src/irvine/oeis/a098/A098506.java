package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000108;

/**
 * A098506 Row sums of the number triangle A098505.
 * @author Gregory Morse
 */
public class A098506 extends Sequence0 {

  private final A000108 mCatalan = new A000108();
  private long mN = -1;

  @Override
  public Z next() {
    final long n = ++mN;
    final Z d = mCatalan.next();
    Z c = Z.ONE;
    Z sum = Z.ZERO;
    for (long k = 0; k < (n + 1) / 2; ++k) {
      sum = sum.add(c.divide(c.gcd(d)));
      c = c.multiply(n - k).divide(k + 1);
    }
    return (n & 1) == 0 ? sum.multiply2().add(c.divide(c.gcd(d))) : sum.multiply2();
  }
}
