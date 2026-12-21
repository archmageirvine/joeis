package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191840 Ordered sequence of nonnegative differences 2*f-g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191840 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191840() {
    super(1, 1, 2, -1, true);
  }
}
