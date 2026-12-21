package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191980 Ordered sums f+5g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A191980 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191980() {
    super(1, 3, 1, 5, false);
  }
}
