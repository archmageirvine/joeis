package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191881 Ordered sequence of nonnegative differences 5*f-g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191881 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191881() {
    super(1, 1, 5, -1, true);
  }
}
