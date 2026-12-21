package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191926 Ordered sequence of nonnegative differences 3f-2g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191926 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191926() {
    super(1, 3, 3, -2, true);
  }
}
