package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012900 Expansion of e.g.f.: arcsin(arcsin(x)+log(x+1))=2*x-1/2!*x^2+11/3!*x^3-30/4!*x^4+471/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012900 extends EgfSequence {

  /** Construct the sequence. */
  public A012900() {
    super(0, "asin((asin(x)+log(1+x)))");
  }
}
