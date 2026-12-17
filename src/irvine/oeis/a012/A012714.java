package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012714 E.g.f.: cos(arctanh(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-31/4!*x^4-140/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012714 extends EgfSequence {

  /** Construct the sequence. */
  public A012714() {
    super(0, "cos((atanh(x)*exp(x)))");
  }
}
