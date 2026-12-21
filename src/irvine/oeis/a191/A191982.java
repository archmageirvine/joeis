package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191982 Ordered sequence of nonnegative differences 5*f-g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191982 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191982() {
    super(1, 3, 5, -1, true);
  }
}
