package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191918 Ordered sequence of nonnegative differences 2*f-g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191918 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191918() {
    super(1, 3, 2, -1, true);
  }
}
