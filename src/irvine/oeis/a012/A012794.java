package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012794 sech(sec(x)*arcsin(x))=1-1/2!*x^2-11/4!*x^4-85/6!*x^6+4457/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012794 extends EgfSequence {

  /** Construct the sequence. */
  public A012794() {
    super(0, 2, "sech((sec(x)*asin(x)))");
  }
}
