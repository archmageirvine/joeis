package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191839 Ordered sequence of nonnegative differences f-2*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191839 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191839() {
    super(1, 1, 1, -2, true);
  }
}
