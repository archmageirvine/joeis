package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191838 Ordered sums f+2*g, where f and g are positive Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A191838 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191838() {
    super(1, 1, 1, 2, false);
  }
}
