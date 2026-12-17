package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013501 Expansion of e.g.f.: exp(sec(x)-exp(x))=1-x+1/2!*x^2-2/3!*x^3+9/4!*x^4-32/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013501 extends EgfSequence {

  /** Construct the sequence. */
  public A013501() {
    super(0, "exp((sec(x)-exp(x)))");
  }
}
