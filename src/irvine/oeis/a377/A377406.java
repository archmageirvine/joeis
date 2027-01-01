package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A377406 Primes which are sums of a prime triple (p, p+4, p+6).
 * @author Gregory Morse
 */
public class A377406 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A377406() {
    super(1, p -> {
      final Z q = p.subtract(10).divide(3);
      return p.mod(3) == 1 && q.isProbablePrime() && q.add(4).isProbablePrime() && q.add(6).isProbablePrime();
    });
  }
}
