package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A118072 Primes which are the sum of a twin prime pair - 1.
 * @author Gregory Morse
 */
public class A118072 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A118072() {
    super(1, p -> {
      final Z q = p.subtract(1).divide2();
      return q.isProbablePrime() && q.add(2).isProbablePrime();
    });
  }
}
