package irvine.oeis.a277;

import irvine.oeis.FilterSequence;
import irvine.oeis.a276.A276573;

/**
 * A277888 Primes in A276573, the infinite trunk of least squares beanstalk.
 * @author Gregory Morse
 */
public class A277888 extends FilterSequence {

  /** Construct the sequence. */
  public A277888() {
    super(1, new A276573(), v -> v.isProbablePrime());
  }
}
