package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013319 E.g.f.: cosh(exp(x)-cos(x))=1+1/2!*x^2+6/3!*x^3+17/4!*x^4+40/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013319 extends EgfSequence {

  /** Construct the sequence. */
  public A013319() {
    super(0, "cosh((exp(x)-cos(x)))");
  }
}
