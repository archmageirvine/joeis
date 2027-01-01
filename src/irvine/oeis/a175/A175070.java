package irvine.oeis.a175;

import irvine.math.z.Z;

/**
 * A175070 a(n) is the sum of perfect divisors of n - n, where a perfect divisor of n is a divisor d such that d^k = n for some k &gt;= 1.
 * @author Gregory Morse
 */
public class A175070 extends A175067 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    return super.next().subtract(mN);
  }
}
