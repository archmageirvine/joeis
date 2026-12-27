package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.a001.A001359;

/**
 * A088176 Primes such that the previous two primes are a twin prime pair.
 * @author Gregory Morse
 */
public class A088176 extends A001359 {

  @Override
  public Z next() {
    return mPrime.nextPrime(super.next().add(2));
  }
}
