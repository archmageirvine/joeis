package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191924 Ordered sums 2*f+3*g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191924 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191924() {
    super(1, 3, 2, 3, false);
  }
}
