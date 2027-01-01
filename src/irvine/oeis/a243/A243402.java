package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A243402 Primes p such that p^10 - p^9 - p^8 - p^7 - p^6 - p^5 - p^4 - p^3 - p^2 - p - 1 is prime.
 * @author Gregory Morse
 */
public class A243402 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A243402() {
    super(1, p -> {
      final Z t = p.pow(10);
      return t.subtract(t.subtract(1).divide(p.subtract(1))).isProbablePrime();
    });
  }
}
