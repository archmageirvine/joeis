package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191920 Ordered sums f+3*g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191920 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191920() {
    super(1, 3, 1, 3, false);
  }
}
