package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191891 Ordered sums 4*f+5*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191891 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191891() {
    super(1, 1, 4, 5, false);
  }
}
