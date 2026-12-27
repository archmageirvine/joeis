package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013238 Expansion of e.g.f.: cos(log(x+1)-tan(x))=1-3/4!*x^4-90/6!*x^6+168/7!*x^7-4515/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013238 extends EgfSequence {

  /** Construct the sequence. */
  public A013238() {
    super(0, "cos((log(1+x)-tan(x)))");
  }
}
