package irvine.oeis.a192;

import irvine.oeis.FibonacciPairSequence;

/**
 * A192045 Ordered sums 3*f+5*g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A192045 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A192045() {
    super(1, 3, 3, 5, false);
  }
}
