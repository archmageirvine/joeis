package irvine.oeis.a400;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002450;
import irvine.oeis.a020.A020639;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A400723 Least prime factor of (4^n - 1)/3.
 * @author Gregory Morse
 */
public class A400723 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A400723() {
    super(2, DirectSequence.create(new A020639()), new A002450());
  }
}
