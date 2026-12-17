package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013018 E.g.f.: cos(sinh(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3-11/4!*x^4+10/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013018 extends EgfSequence {

  /** Construct the sequence. */
  public A013018() {
    super(0, "cos((sinh(x)+log(1+x)))");
  }
}
