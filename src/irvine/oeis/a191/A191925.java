package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191925 Ordered sequence of nonnegative differences 2f-3g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191925 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191925() {
    super(1, 3, 2, -3, true);
  }
}
