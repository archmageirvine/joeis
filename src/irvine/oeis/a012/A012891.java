package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012891 Expansion of e.g.f.: cos(sin(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+5/4!*x^4-10/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012891 extends EgfSequence {

  /** Construct the sequence. */
  public A012891() {
    super(0, "cos((sin(x)+log(1+x)))");
  }
}
