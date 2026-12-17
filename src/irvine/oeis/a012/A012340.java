package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012340 exp(arcsin(x)*arcsin(x))=1+2/2!*x^2+20/4!*x^4+488/6!*x^6+22416/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012340 extends EgfSequence {

  /** Construct the sequence. */
  public A012340() {
    super(0, 2, "exp((asin(x)^2))");
  }
}
