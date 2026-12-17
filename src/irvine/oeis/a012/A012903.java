package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012903 Expansion of e.g.f.: cos(arcsin(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3-11/4!*x^4+10/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012903 extends EgfSequence {

  /** Construct the sequence. */
  public A012903() {
    super(0, "cos((asin(x)+log(1+x)))");
  }
}
