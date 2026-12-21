package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191983 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={1,5}.
 * @author Gregory Morse
 */
public class A191983 extends UnionSequence {

  /** Construct the sequence. */
  public A191983() {
    super(1, new A191981(), new A191982());
  }
}
