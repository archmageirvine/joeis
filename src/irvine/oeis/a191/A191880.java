package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191880 Ordered sequence of nonnegative differences f-5*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191880 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191880() {
    super(1, 1, 1, -5, true);
  }
}
