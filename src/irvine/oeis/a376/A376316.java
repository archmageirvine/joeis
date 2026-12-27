package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a267.A267124;

/**
 * A376316 Number of primes between successive primitive practical numbers. That is, number of primes p such that A267124(n) &lt; p &lt;= A267124(n+1).
 * @author Gregory Morse
 */
public class A376316 extends Sequence1 {

  private final Sequence mPractical = new A267124();
  private Z mA = mPractical.next();

  @Override
  public Z next() {
    final Z a = mA;
    mA = mPractical.next();
    return Functions.PRIME_PI.z(mA).subtract(Functions.PRIME_PI.z(a));
  }
}
