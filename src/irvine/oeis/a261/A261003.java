package irvine.oeis.a261;

import irvine.oeis.base.DyckPathHeightSum;

/**
 * A261003 a(n) = A136439(n) + Catalan(n).
 * @author Gregory Morse
 */
public class A261003 extends DyckPathHeightSum {

  /** Construct the sequence. */
  public A261003() {
    super(0, true);
  }
}
