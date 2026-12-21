package irvine.oeis.a192;

import irvine.oeis.FibonacciPairSequence;

/**
 * A192046 Ordered sequence of nonnegative differences 3f-5g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A192046 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A192046() {
    super(1, 3, 3, -5, true);
  }
}
