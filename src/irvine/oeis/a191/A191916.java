package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191916 Ordered sums f+2g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191916 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191916() {
    super(1, 3, 1, 2, false);
  }
}
