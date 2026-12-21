package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191851 Ordered nonnegative difference f-4*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191851 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191851() {
    super(1, 1, 1, -4, true);
  }
}
