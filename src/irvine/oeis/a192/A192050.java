package irvine.oeis.a192;

import irvine.oeis.FibonacciPairSequence;

/**
 * A192050 Ordered sequence of nonnegative differences 4*f-5*g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A192050 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A192050() {
    super(1, 3, 4, -5, true);
  }
}
