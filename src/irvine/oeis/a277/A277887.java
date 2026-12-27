package irvine.oeis.a277;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a276.A276573;

/**
 * A277887 Positions of primes in A276573, the infinite trunk of least squares beanstalk.
 * @author Gregory Morse
 */
public class A277887 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A277887() {
    super(1, 0, new A276573(), v -> v.isProbablePrime());
  }
}
