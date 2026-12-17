package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012395 sech(tan(x)*tan(x))=1-12/4!*x^4-480/6!*x^6-15792/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012395 extends EgfSequence {

  /** Construct the sequence. */
  public A012395() {
    super(0, 2, "sech((tan(x)^2))");
  }
}
