package irvine.oeis.a057;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A057739 Primes of the form 3^p + 2, where p is prime.
 * @author Georg Fischer
 */
public class A057739 extends Sequence1 {

  private final A057738 mPrimes = new A057738();

  @Override
  public Z next() {
    return Z.THREE.pow(mPrimes.next()).add(2);
  }
}
