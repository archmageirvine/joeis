package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191844 Ordered nonnegative differences 3*f-g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191844 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191844() {
    super(1, 1, 3, -1, true);
  }
}
