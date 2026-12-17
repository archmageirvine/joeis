package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013330 E.g.f.: tan(exp(x)-sec(x))=x+3/3!*x^3-4/4!*x^4+37/5!*x^5-180/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013330 extends EgfSequence {

  /** Construct the sequence. */
  public A013330() {
    super(0, "tan((exp(x)-sec(x)))");
  }
}
