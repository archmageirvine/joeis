package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191876 Ordered sequence of nonnegative differences 3*f-4*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191876 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191876() {
    super(1, 1, 3, -4, false);
  }
}
