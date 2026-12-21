package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191875 Ordered sums 3*f+4*g, where f and g are Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191875 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191875() {
    super(1, 1, 3, 4, false);
  }
}
