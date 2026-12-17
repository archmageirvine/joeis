package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012969 Expansion of e.g.f.: cosh(arctan(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+19/4!*x^4-140/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012969 extends EgfSequence {

  /** Construct the sequence. */
  public A012969() {
    super(0, "cosh((atan(x)+log(1+x)))");
  }
}
