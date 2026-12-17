package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013069 Expansion of e.g.f.: exp(arcsinh(x)+log(x+1))=1+2*x+3/2!*x^2+3/3!*x^3-3/4!*x^4-15/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013069 extends EgfSequence {

  /** Construct the sequence. */
  public A013069() {
    super(0, "exp((asinh(x)+log(1+x)))");
  }
}
