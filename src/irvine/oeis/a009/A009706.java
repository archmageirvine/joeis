package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009706 tan(sinh(x)*tan(x))=2/2!*x^2+12/4!*x^4+382/6!*x^6+23352/8!*x^8...
 * @author Sean A. Irvine
 */
public class A009706 extends EgfSequence {

  /** Construct the sequence. */
  public A009706() {
    super(0, 2, "tan(sinh(x)*tan(x))");
  }
}
