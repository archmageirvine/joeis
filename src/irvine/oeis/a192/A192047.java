package irvine.oeis.a192;

import irvine.oeis.FibonacciPairSequence;

/**
 * A192047 Ordered sequence of nonnegative differences 5f-3g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A192047 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A192047() {
    super(1, 3, 5, -3, true);
  }
}
