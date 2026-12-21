package irvine.oeis.a192;

import irvine.oeis.UnionSequence;

/**
 * A192048 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={3,5}.
 * @author Gregory Morse
 */
public class A192048 extends UnionSequence {

  /** Construct the sequence. */
  public A192048() {
    super(1, new A192046(), new A192047());
  }
}
