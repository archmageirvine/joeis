package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A347110 Primes p such that 2*p+1 and (2*p)^2+(2*p+1)^2 are also prime.
 * @author Gregory Morse
 */
public class A347110 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A347110() {
    super(1, p -> {
      final Z q = p.multiply2().add(1);
      return q.isProbablePrime() && p.multiply2().square().add(q.square()).isProbablePrime();
    });
  }
}
