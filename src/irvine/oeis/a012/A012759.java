package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012759 Expansion of e.g.f.: arctan(cosh(x)*log(x+1))=x-1/2!*x^2+3/3!*x^3-57/5!*x^5+405/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012759 extends EgfSequence {

  /** Construct the sequence. */
  public A012759() {
    super(0, "atan((cosh(x)*log(1+x)))");
  }
}
