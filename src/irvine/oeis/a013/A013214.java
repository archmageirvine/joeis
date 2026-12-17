package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013214 E.g.f.: cos(log(x+1)-sin(x))= 1-3/4!*x^4+30/5!*x^5-180/6!*x^6+1113/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013214 extends EgfSequence {

  /** Construct the sequence. */
  public A013214() {
    super(0, "cos((log(1+x)-sin(x)))");
  }
}
