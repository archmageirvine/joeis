package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A127313 Primes p such that p+q+r, where p, q, r are consecutive primes, equals s+t+1, where s and t are consecutive primes.
 * @author Gregory Morse
 */
public class A127313 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A127313() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      final Z r = Functions.NEXT_PRIME.z(q);
      final Z s = p.add(q).add(r).subtract(1);
      return Functions.PREV_PRIME.z(s.divide2().add(1)).add(Functions.NEXT_PRIME.z(s.divide2())).equals(s);
    });
  }
}
