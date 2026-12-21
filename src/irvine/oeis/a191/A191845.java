package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191845 Ordered nonnegative differences c*f-d*g, where f and g are positive Fibonacci numbers, and {c,d}={1,3}.
 * @author Gregory Morse
 */
public class A191845 extends UnionSequence {

  /** Construct the sequence. */
  public A191845() {
    super(1, new A191843(), new A191844());
  }
}
