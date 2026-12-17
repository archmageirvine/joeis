package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012320 Expansion of e.g.f.: cos(arcsin(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-27/4!*x^4-100/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012320 extends EgfSequence {

  /** Construct the sequence. */
  public A012320() {
    super(0, "cos((asin(x)*exp(x)))");
  }
}
