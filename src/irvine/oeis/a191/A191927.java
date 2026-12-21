package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191927 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={2,3}.
 * @author Gregory Morse
 */
public class A191927 extends UnionSequence {

  /** Construct the sequence. */
  public A191927() {
    super(1, new A191925(), new A191926());
  }
}
