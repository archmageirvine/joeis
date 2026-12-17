package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012675 sech(tanh(x)*tan(x))=1-12/4!*x^4+2128/8!*x^8+3482688/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012675 extends EgfSequence {

  /** Construct the sequence. */
  public A012675() {
    super(0, 4, "sech((tanh(x)*tan(x)))");
  }
}
