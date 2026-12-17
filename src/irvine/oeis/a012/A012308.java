package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012308 Expansion of e.g.f. cos(arcsin(x)*log(x+1))=1-12/4!*x^4+60/5!*x^5-450/6!*x^6+2940/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012308 extends EgfSequence {

  /** Construct the sequence. */
  public A012308() {
    super(0, "cos((asin(x)*log(1+x)))");
  }
}
