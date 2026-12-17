package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012912 Expansion of e.g.f.: exp(arcsin(x)+sin(x))=1+2*x+4/2!*x^2+8/3!*x^3+16/4!*x^4+42/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012912 extends EgfSequence {

  /** Construct the sequence. */
  public A012912() {
    super(0, "exp((asin(x)+sin(x)))");
  }
}
