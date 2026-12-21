package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191852 Ordered nonnegative differences 4*f-g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191852 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191852() {
    super(1, 1, 4, -1, true);
  }
}
