package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191847 Ordered nonnegative differences 2*f-3*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191847 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191847() {
    super(1, 1, 2, -3, true);
  }
}
