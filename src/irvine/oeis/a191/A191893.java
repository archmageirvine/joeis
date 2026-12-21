package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191893 Ordered sequence of nonnegative differences 5*f-4*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191893 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191893() {
    super(1, 1, 5, -4, true);
  }
}
