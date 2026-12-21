package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191892 Ordered sequence of nonnegative differences 4*f-5*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191892 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191892() {
    super(1, 1, 4, -5, true);
  }
}
