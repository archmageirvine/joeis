package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191979 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={3,4}.
 * @author Gregory Morse
 */
public class A191979 extends UnionSequence {

  /** Construct the sequence. */
  public A191979() {
    super(1, new A191977(), new A191978());
  }
}
