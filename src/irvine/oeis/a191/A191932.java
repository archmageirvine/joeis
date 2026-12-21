package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191932 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={1,4}.
 * @author Gregory Morse
 */
public class A191932 extends UnionSequence {

  /** Construct the sequence. */
  public A191932() {
    super(1, new A191930(), new A191931());
  }
}
