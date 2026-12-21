package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191921 Ordered sequence of nonnegative differences f-3*g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191921 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191921() {
    super(1, 3, 1, -3, true);
  }
}
