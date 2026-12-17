package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012888 E.g.f.: sin(sin(x)+log(x+1))=2*x-1/2!*x^2-7/3!*x^3+18/4!*x^4-13/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012888 extends EgfSequence {

  /** Construct the sequence. */
  public A012888() {
    super(0, "sin((sin(x)+log(1+x)))");
  }
}
