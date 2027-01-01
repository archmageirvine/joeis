package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A152091 Primes which are the sum of cousin prime pairs + 1.
 * @author Gregory Morse
 */
public class A152091 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A152091() {
    super(2, p -> {
      final Z q = p.subtract(5).divide2();
      return q.isProbablePrime() && q.add(4).isProbablePrime();
    });
  }
}
