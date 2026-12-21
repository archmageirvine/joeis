package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191843 Ordered nonnegative differences f-3*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191843 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191843() {
    super(1, 1, 1, -3, true);
  }
}
