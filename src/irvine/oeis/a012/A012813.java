package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012813 sech(sec(x)*arctan(x))=1-1/2!*x^2+1/4!*x^4-145/6!*x^6+6977/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012813 extends EgfSequence {

  /** Construct the sequence. */
  public A012813() {
    super(0, 2, "sech((sec(x)*atan(x)))");
  }
}
