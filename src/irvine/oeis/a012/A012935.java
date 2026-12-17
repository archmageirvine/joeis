package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012935 Expansion of e.g.f.: sech(tan(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+45/4!*x^4-300/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012935 extends EgfSequence {

  /** Construct the sequence. */
  public A012935() {
    super(0, "sech((tan(x)+log(1+x)))");
  }
}
