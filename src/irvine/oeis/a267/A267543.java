package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A267543 Primes p such that 3*p+1 is divisible by the sum of digits of 2*p+1.
 * @author Gregory Morse
 */
public class A267543 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A267543() {
    super(1, p -> p.multiply(3).add(1).mod(Functions.DIGIT_SUM.l(p.multiply2().add(1))) == 0);
  }
}
