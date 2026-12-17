package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013080 Expansion of e.g.f.: sech(arcsinh(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+69/4!*x^4-330/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013080 extends EgfSequence {

  /** Construct the sequence. */
  public A013080() {
    super(0, "sech((asinh(x)+log(1+x)))");
  }
}
