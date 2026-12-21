package irvine.oeis.a192;

import irvine.oeis.FibonacciPairSequence;

/**
 * A192049 Ordered sums 4*f+5*g, where f and g are Lucas numbers (A000032 beginning at 1).
 * @author Gregory Morse
 */
public class A192049 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A192049() {
    super(1, 3, 4, 5, false);
  }
}
