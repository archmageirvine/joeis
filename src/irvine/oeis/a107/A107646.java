package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.a001.A001359;
import irvine.oeis.a118.A118385;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A107646 Primes from concatenating twin primes.
 * @author Georg Fischer
 */
public class A107646 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A107646() {
    super(new A118385(1, new A001359() {
      @Override
      public Z next() {
        final Z p = super.next();
        return new Z(p.toString() + p.add(2));
      }
    }, 10));
  }
}
