package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191923 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={1,3}.
 * @author Gregory Morse
 */
public class A191923 extends UnionSequence {

  /** Construct the sequence. */
  public A191923() {
    super(1, new A191921(), new A191922());
  }
}
