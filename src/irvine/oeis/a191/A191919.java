package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191919 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={1,2}.
 * @author Gregory Morse
 */
public class A191919 extends UnionSequence {

  /** Construct the sequence. */
  public A191919() {
    super(1, new A191917(), new A191918());
  }
}
