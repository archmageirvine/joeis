package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A376334 Integer part of the product of three consecutive primes divided by their sum.
 * @author Gregory Morse
 */
public class A376334 extends Sequence1 {

  private final Sequence mPrimes = new A000040();
  private Z mP = mPrimes.next();
  private Z mQ = mPrimes.next();

  @Override
  public Z next() {
    final Z r = mPrimes.next();
    final Z value = mP.multiply(mQ).multiply(r).divide(mP.add(mQ).add(r));
    mP = mQ;
    mQ = r;
    return value;
  }
}
