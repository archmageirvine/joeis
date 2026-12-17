package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013416 Expansion of e.g.f.: exp(arcsin(x)-arcsinh(x))=1+2/3!*x^3+40/6!*x^6+450/7!*x^7+2240/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013416 extends EgfSequence {

  /** Construct the sequence. */
  public A013416() {
    super(0, "exp((asin(x)-asinh(x)))");
  }
}
