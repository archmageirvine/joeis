package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A368691 Primes p such that p + 4 * q is prime, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A368691 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A368691() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.add(q.multiply(4)).isProbablePrime();
    });
  }
}
