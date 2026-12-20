package irvine.oeis.a252;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a039.A039951;

/**
 * A252802 Primes whose trajectory under the map x -&gt; A039951(x) enters the cycle {3, 11, 71}.
 * @author Georg Fischer
 */
public class A252802 extends A039951 {

  private final A000040 mPrimes = new A000040();

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrimes.next();
      final HashSet<Z> seen = new HashSet<>();
      for (Z t = p; seen.add(t); t = leastPrime(t)) {
        if (Z.THREE.equals(t)) {
          return p;
        }
      }
    }
  }
}
