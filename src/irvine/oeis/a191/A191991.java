package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191991 Ordered sequence of nonnegative differences c*f-d*g, where f and g are Lucas numbers (A000032 beginning at 1) and {c,d}={2,5}.
 * @author Gregory Morse
 */
public class A191991 extends UnionSequence {

  /** Construct the sequence. */
  public A191991() {
    super(1, new A191989(), new A191990());
  }
}
