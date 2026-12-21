package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191887 Ordered sums 3*f+5*g, where f and g are Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191887 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191887() {
    super(1, 1, 3, 5, false);
  }
}
