package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191990 Ordered sequence of nonnegative differences 5f-2g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191990 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191990() {
    super(1, 3, 5, -2, true);
  }
}
