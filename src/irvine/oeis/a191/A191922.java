package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191922 Ordered sequence of nonnegative differences 3*f-g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191922 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191922() {
    super(1, 3, 3, -1, true);
  }
}
