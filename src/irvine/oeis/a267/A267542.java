package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A267542 Primes p such that 2*p+1 is divisible by the sum of digits of p+1.
 * @author Gregory Morse
 */
public class A267542 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A267542() {
    super(1, p -> p.multiply2().add(1).mod(Functions.DIGIT_SUM.l(p.add(1))) == 0);
  }
}
