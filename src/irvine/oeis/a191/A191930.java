package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191930 Ordered sequence of nonnegative differences f-4g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191930 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191930() {
    super(1, 3, 1, -4, true);
  }
}
