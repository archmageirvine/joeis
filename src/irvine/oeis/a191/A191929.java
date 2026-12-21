package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191929 Ordered sums f+4g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191929 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191929() {
    super(1, 3, 1, 4, false);
  }
}
