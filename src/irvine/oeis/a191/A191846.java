package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191846 Ordered sums 2*f+3*g, where f and g are Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191846 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191846() {
    super(1, 1, 2, 3, false);
  }
}
