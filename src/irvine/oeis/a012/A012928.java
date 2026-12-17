package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012928 Expansion of e.g.f.: cos(tan(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3-19/4!*x^4+20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012928 extends EgfSequence {

  /** Construct the sequence. */
  public A012928() {
    super(0, "cos((tan(x)+log(1+x)))");
  }
}
