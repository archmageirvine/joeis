package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191889 Ordered sequence of nonnegative differences 5*f-3*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191889 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191889() {
    super(1, 1, 5, -3, true);
  }
}
