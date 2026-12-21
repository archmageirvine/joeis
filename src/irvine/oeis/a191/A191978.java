package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191978 Ordered sequence of nonnegative differences 4f-3g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191978 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191978() {
    super(1, 3, 4, -3, true);
  }
}
