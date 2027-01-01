package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A339920 Primes p such that p^2 - p*q + q^2 is prime, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A339920 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A339920() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.square().add(q.multiply(q.subtract(p))).isProbablePrime();
    });
  }
}
