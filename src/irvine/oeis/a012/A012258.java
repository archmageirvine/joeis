package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012258 Expansion of e.g.f.: exp(arctanh(arcsin(x)))=1+x+1/2!*x^2+4/3!*x^3+13/4!*x^4+84/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012258 extends EgfSequence {

  /** Construct the sequence. */
  public A012258() {
    super(0, "exp(atanh(asin(x)))");
  }
}
