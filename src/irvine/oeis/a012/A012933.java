package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012933 Expansion of e.g.f.: cosh(tan(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+51/4!*x^4-180/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012933 extends EgfSequence {

  /** Construct the sequence. */
  public A012933() {
    super(0, "cosh((tan(x)+log(1+x)))");
  }
}
