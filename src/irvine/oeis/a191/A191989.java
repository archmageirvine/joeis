package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191989 Ordered sequence of nonnegative differences 2f-5g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191989 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191989() {
    super(1, 3, 2, -5, true);
  }
}
