package irvine.oeis.a251;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A251551 a(n) = A251546(n) - A251549(n).
 * @author Gregory Morse
 */
public class A251551 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A251551() {
    super(1, SUB, "", new A251546(), new A251549());
  }
}
