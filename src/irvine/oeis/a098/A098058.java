package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A098058 Prime(n) such that 4 does not divide the difference between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A098058 extends A000040 {

  @Override
  public Z next() {
    Z p;
    do {
      p = super.next();
    } while (mPrime.nextPrime(p).subtract(p).mod(4) == 0);
    return p;
  }
}
