package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013332 Expansion of e.g.f.: cos(exp(x)-sec(x))=1-1/2!*x^2-3/4!*x^4+20/5!*x^5+3/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013332 extends EgfSequence {

  /** Construct the sequence. */
  public A013332() {
    super(0, "cos((exp(x)-sec(x)))");
  }
}
