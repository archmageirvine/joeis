package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A245877 Primes p such that p - d and p + d are also primes, where d is the largest digit of p.
 * @author Gregory Morse
 */
public class A245877 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A245877() {
    super(1, p -> {
      final long d = Functions.DIGIT_MAX.l(p);
      return p.subtract(d).isProbablePrime() && p.add(d).isProbablePrime();
    });
  }
}
