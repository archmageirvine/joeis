package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A347165 Primes p such that 2*p-1 and (2*p-1)^2+(2*p)^2 are also prime.
 * @author Gregory Morse
 */
public class A347165 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A347165() {
    super(1, p -> {
      final Z q = p.multiply2().subtract(1);
      return q.isProbablePrime() && p.multiply2().square().add(q.square()).isProbablePrime();
    });
  }
}
