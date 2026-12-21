package irvine.oeis.a191;

import irvine.oeis.FibonacciPairSequence;
import irvine.oeis.UnionSequence;

/**
 * A191878 Ordered sequence of nonnegative differences c*f-d*g, where f and g are positive Fibonacci numbers (A000045) and {c,d}={3,4}.
 * @author Gregory Morse
 */
public class A191878 extends UnionSequence {

  /** Construct the sequence. */
  public A191878() {
    super(1, new FibonacciPairSequence(1, 1, 3, -4, true), new A191877());
  }
}
