package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013479 cosh(cos(x)-cosh(x))=1+12/4!*x^4+1792/8!*x^8+889152/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013479 extends EgfSequence {

  /** Construct the sequence. */
  public A013479() {
    super(0, 4, "cosh((cosh(x)-cos(x)))");
  }
}
