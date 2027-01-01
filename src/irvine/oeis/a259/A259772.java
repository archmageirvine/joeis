package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A259772 Primes p such that p^3 + q^2 + r is also prime, where p,q,r are consecutive primes.
 * @author Gregory Morse
 */
public class A259772 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A259772() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.pow(3).add(q.square()).add(Functions.NEXT_PRIME.z(q)).isProbablePrime();
    });
  }
}
