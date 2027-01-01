package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A238136 Primes p such that p^4-p^3+1 and p^4-p^3-1 are also primes.
 * @author Gregory Morse
 */
public class A238136 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A238136() {
    super(1, p -> {
      final Z t = p.pow(3).multiply(p.subtract(1));
      return t.subtract(1).isProbablePrime() && t.add(1).isProbablePrime();
    });
  }
}
