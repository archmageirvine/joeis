package irvine.oeis.a192;

import irvine.oeis.FibonacciPairSequence;

/**
 * A192051 Ordered sequence of nonnegative differences 5f-4g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A192051 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A192051() {
    super(1, 3, 5, -4, true);
  }
}
