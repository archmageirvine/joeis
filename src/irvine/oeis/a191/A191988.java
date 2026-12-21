package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;

/**
 * A191988 Ordered sums 2*f+5*g, where f and g are Lucas numbers beginning at 1 (A000204).
 * @author Gregory Morse
 */
public class A191988 extends FibonacciPairSequence {

  /** Construct the sequence. */
  public A191988() {
    super(1, 3, 2, 5, false);
  }
}
