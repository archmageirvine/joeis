package irvine.oeis.a210;

import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A210480 Number of primes p&lt;n with p-1 and p+1 both practical, and n-p prime or practical.
 * @author Gregory Morse
 */
public class A210480 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A210480() {
    super(1, new A210479(), n -> 2, n -> n);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return isPrime(n - k) || isPractical(n - k);
  }
}
