package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013250 Expansion of e.g.f.: cos(log(x+1)-arctan(x))=1-3/4!*x^4+40/5!*x^5-250/6!*x^6+840/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013250 extends EgfSequence {

  /** Construct the sequence. */
  public A013250() {
    super(0, "cos((log(1+x)-atan(x)))");
  }
}
