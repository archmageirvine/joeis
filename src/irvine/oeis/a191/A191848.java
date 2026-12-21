package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191848 Ordered difference 3*f-2*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191848 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191848() {
    super(1, 1, 3, -2, true);
  }
}
