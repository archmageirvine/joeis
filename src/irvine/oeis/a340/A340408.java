package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A340408 Primes p such that p*q+q*r+r*s is prime, where q,r,s are the next primes after p.
 * @author Gregory Morse
 */
public class A340408 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A340408() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      final Z r = Functions.NEXT_PRIME.z(q);
      return p.multiply(q).add(r.multiply(q.add(Functions.NEXT_PRIME.z(r)))).isProbablePrime();
    });
  }
}
