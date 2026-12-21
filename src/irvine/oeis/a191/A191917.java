package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191917 Ordered sequence of nonnegative differences f-2*g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191917 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191917() {
    super(1, 3, 1, -2, true);
  }
}
