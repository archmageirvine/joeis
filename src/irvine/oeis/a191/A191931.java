package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191931 Ordered sequence of nonnegative differences 4f-g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191931 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191931() {
    super(1, 3, 4, -1, true);
  }
}
