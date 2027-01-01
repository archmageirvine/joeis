package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A270992 Number of distinct prime divisors of prime(n)+1 and prime(n+1)+1.
 * @author Gregory Morse
 */
public class A270992 extends A000040 {

  private Z mPrev = super.next().add(1);

  @Override
  public Z next() {
    final Z prev = mPrev;
    mPrev = super.next().add(1);
    return Functions.OMEGA.z(prev.gcd(mPrev));
  }
}
