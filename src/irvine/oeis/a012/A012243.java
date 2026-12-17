package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012243 -log(cos(arctanh(x)))=1/2!*x^2+10/4!*x^4+280/6!*x^6+15440/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012243 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012243() {
    super(0, 2, 2, "-log(cos(atanh(x)))");
  }
}
