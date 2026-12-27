package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A174519 Sum of 3 consecutive primes and of all composite numbers in-between.
 * @author Gregory Morse
 */
public class A174519 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private Z mA = mPrimes.next();
  private Z mB = mPrimes.next();

  @Override
  public Z next() {
    final Z p = mA;
    mA = mB;
    mB = mPrimes.next();
    return p.add(mB).multiply(mB.subtract(p).add(1)).divide2();
  }
}
