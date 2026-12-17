package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012736 sec(arctanh(x)*arctan(x)) = 1+12/4!*x^4+20048/8!*x^8+255870912/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012736 extends EgfSequence {

  /** Construct the sequence. */
  public A012736() {
    super(0, 4, "sec((atanh(x)*atan(x)))");
  }
}
