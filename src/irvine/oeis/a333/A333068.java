package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A333068 a(1) = 1; for n &gt; 1, a(n) = n*(n-1)/2 + ((a(n-1)-1) mod n) + 1, the a(n-1)-th term of the n-th row of the triangle of positive integers, indexed in cyclic manner.
 * @author Gregory Morse
 */
public class A333068 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    ++mN;
    mA = Z.valueOf(mN).multiply(mN - 1).divide2().add(mA.subtract(1).mod(mN) + 1);
    return mA;
  }
}
