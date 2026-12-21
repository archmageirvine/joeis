package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191883 Ordered sums 2*f+5*g, where f and g are Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191883 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191883() {
    super(1, 1, 2, 5, false);
  }
}
