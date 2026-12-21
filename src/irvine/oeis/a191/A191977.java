package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191977 Ordered sequence of nonnegative differences 3f-4g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191977 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191977() {
    super(1, 3, 3, -4, true);
  }
}
