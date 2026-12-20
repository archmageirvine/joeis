package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a143.A143293;

/**
 * A225728 Primes p such that sum of primorials (A143293) not including p as a factor is divisible by p.
 * @author Georg Fischer
 */
public class A225728 extends A143293 {

  private final A000040 mPrimes = new A000040();

  /** Construct the sequence. */
  public A225728() {
    setOffset(1);
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrimes.next();
      if (super.next().mod(p).isZero()) {
        return p;
      }
    }
  }
}
