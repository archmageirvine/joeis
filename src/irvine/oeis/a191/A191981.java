package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191981 Ordered sequence of nonnegative differences f-5g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191981 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191981() {
    super(1, 3, 1, -5, true);
  }
}
