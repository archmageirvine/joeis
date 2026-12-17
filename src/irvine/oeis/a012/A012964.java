package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012964 Expansion of e.g.f.: cos(arctan(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+13/4!*x^4-20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012964 extends EgfSequence {

  /** Construct the sequence. */
  public A012964() {
    super(0, "cos((atan(x)+log(1+x)))");
  }
}
