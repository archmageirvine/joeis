package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191842 Ordered sums f+3*g, where f and g are Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191842 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191842() {
    super(1, 1, 1, 3, false);
  }
}
