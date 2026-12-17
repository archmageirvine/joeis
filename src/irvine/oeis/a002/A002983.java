package irvine.oeis.a002;

import irvine.oeis.gf.EgfSequence;

/**
 * A002983 Expansion of e.g.f. 1/(1 - x*exp(x) + x^2*exp(2*x)).
 * @author Sean A. Irvine
 */
public class A002983 extends EgfSequence {

  /** Construct the sequence. */
  public A002983() {
    super(0, "1/(1-x*exp(x)+x^2*exp(2*x))");
  }
}
