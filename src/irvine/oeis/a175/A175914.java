package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A175914 Primes p such that p+2*q is prime, where q is the prime after p.
 * @author Gregory Morse
 */
public class A175914 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A175914() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.add(q.multiply(2)).isProbablePrime();
    });
  }
}
