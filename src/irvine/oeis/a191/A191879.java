package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191879 Ordered sums f+5*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191879 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191879() {
    super(1, 1, 1, 5, false);
  }
}
