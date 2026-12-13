package irvine.oeis.a370;

import irvine.oeis.LambdaSequence;

/**
 * A370690 Denominator of sigma(phi(n))/phi(sigma(n)), where sigma is the sum of the divisors function and phi is the Euler totient function.
 * @author Gregory Morse
 */
public class A370690 extends LambdaSequence {

  /** Construct the sequence. */
  public A370690() {
    super(1, n -> A370689.ratio(n).den());
  }
}
