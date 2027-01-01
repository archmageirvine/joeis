package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A238447 Primes p such that f(p) and f(f(p)) are both prime, where f(x) = x^2-x-1.
 * @author Gregory Morse
 */
public class A238447 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A238447() {
    super(1, p -> {
      final Z t = p.multiply(p.subtract(1)).subtract(1);
      return t.isProbablePrime() && t.multiply(t.subtract(1)).subtract(1).isProbablePrime();
    });
  }
}
