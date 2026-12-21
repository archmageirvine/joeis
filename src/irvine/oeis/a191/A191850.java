package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191850 Ordered sums f+4*g, where f and g are Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191850 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191850() {
    super(1, 1, 1, 4, false);
  }
}
