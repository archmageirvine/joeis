package irvine.oeis.a331;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A331259 Numerator of harmonic mean of 3 consecutive primes. Denominators are A331260.
 * @author Gregory Morse
 */
public class A331259 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private Z mA = mPrimes.next();
  private Z mB = mPrimes.next();

  protected Q nextMean() {
    final Z p = mA;
    mA = mB;
    mB = mPrimes.next();
    return new Q(p.multiply(mA).multiply(mB).multiply(3), p.multiply(mA.add(mB)).add(mA.multiply(mB)));
  }

  @Override
  public Z next() {
    return nextMean().num();
  }
}
