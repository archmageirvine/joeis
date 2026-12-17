package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013339 sech(exp(x)-sec(x))=1-1/2!*x^2+1/4!*x^4+20/5!*x^5+23/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013339 extends EgfSequence {

  /** Construct the sequence. */
  public A013339() {
    super(0, "sech((exp(x)-sec(x)))");
  }
}
