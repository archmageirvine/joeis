package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191976 Ordered sums 3*f+4*g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191976 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191976() {
    super(1, 3, 3, 4, false);
  }
}
