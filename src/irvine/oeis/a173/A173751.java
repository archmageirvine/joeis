package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A173751 a(n) = gcd(n, lcm_{p is a prime divisor of n} (p-1)) = gcd(n, A173614(n)).
 * @author Gregory Morse
 */
public class A173751 extends Sequence1 {

  private final A173614 mLcm = new A173614();
  private long mN;

  @Override
  public Z next() {
    return ++mN == 1 ? Z.ONE : mLcm.next().gcd(Z.valueOf(mN));
  }
}
