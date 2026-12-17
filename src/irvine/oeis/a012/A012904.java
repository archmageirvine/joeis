package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012904 E.g.f.: sinh(arcsin(x)+log(x+1))=2*x-1/2!*x^2+11/3!*x^3-30/4!*x^4+215/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012904 extends EgfSequence {

  /** Construct the sequence. */
  public A012904() {
    super(0, "sinh((asin(x)+log(1+x)))");
  }
}
