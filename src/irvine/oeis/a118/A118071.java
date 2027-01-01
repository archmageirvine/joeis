package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A118071 Primes which are the sum of a twin prime pair + 1.
 * @author Gregory Morse
 */
public class A118071 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A118071() {
    super(1, p -> {
      final Z q = p.subtract(3).divide2();
      return q.isProbablePrime() && q.add(2).isProbablePrime();
    });
  }
}
