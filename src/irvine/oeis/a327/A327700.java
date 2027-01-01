package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A327700 Primes p such that p + q*(q-p) and q + p*(q-p) are prime, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A327700 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A327700() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      final Z gap = q.subtract(p);
      return p.add(q.multiply(gap)).isProbablePrime()
        && q.add(p.multiply(gap)).isProbablePrime();
    });
  }
}
