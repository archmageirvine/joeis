package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191849 Ordered nonnegative differences c*f-d*g, where f and g are positive Fibonacci numbers (A000045), and {c,d}={2,3}.
 * @author Gregory Morse
 */
public class A191849 extends UnionSequence {

  /** Construct the sequence. */
  public A191849() {
    super(1, new A191847(), new A191848());
  }
}
