package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191888 Ordered sequence of nonnegative differences 3*f-5*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191888 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191888() {
    super(1, 1, 3, -5, true);
  }
}
