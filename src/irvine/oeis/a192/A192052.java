package irvine.oeis.a192;

import irvine.oeis.UnionSequence;

/**
 * A192052 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={4,5}.
 * @author Gregory Morse
 */
public class A192052 extends UnionSequence {

  /** Construct the sequence. */
  public A192052() {
    super(1, new A192050(), new A192051());
  }
}
