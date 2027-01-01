package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A320445 Primes p such that 2*p-1 and the concatenation of p and 2*p-1 are primes.
 * @author Gregory Morse
 */
public class A320445 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A320445() {
    super(1, p -> {
      final Z q = p.multiply2().subtract(1);
      return q.isProbablePrime() && new Z(p.toString() + q).isProbablePrime();
    });
  }
}
