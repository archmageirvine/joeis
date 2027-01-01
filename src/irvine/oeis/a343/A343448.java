package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A343448 Primes p such that p+q*(r+s) is prime, where p,q,r,s are consecutive primes.
 * @author Gregory Morse
 */
public class A343448 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A343448() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      final Z r = Functions.NEXT_PRIME.z(q);
      return p.add(q.multiply(r.add(Functions.NEXT_PRIME.z(r)))).isProbablePrime();
    });
  }
}
