package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A164623 Primes p such that p*(p-1)/2-5 and p*(p-1)/2+5 are also prime numbers.
 * @author Gregory Morse
 */
public class A164623 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A164623() {
    super(1, p -> {
      final Z t = p.multiply(p.divide2());
      return t.subtract(5).isProbablePrime() && t.add(5).isProbablePrime();
    });
  }
}
