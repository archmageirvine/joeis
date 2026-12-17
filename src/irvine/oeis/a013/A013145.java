package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013145 E.g.f.: cos(tanh(x)+arctan(x))=1-4/2!*x^2+48/4!*x^4-1344/6!*x^6+68096/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013145 extends EgfSequence {

  /** Construct the sequence. */
  public A013145() {
    super(0, 2, "cos((tanh(x)+atan(x)))");
  }
}
