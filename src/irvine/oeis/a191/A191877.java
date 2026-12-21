package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191877 Ordered sequence of nonnegative differences 4*f-3*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191877 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191877() {
    super(1, 1, 4, -3, false);
  }
}
