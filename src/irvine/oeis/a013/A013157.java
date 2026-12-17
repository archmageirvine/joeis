package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013157 Expansion of e.g.f.: arcsin(arctanh(x)+log(x+1))=2*x-1/2!*x^2+12/3!*x^3-30/4!*x^4+526/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013157 extends EgfSequence {

  /** Construct the sequence. */
  public A013157() {
    super(0, "asin((atanh(x)+log(1+x)))");
  }
}
