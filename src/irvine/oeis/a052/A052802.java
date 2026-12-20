package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052802 E.g.f. satisfies A(x) = 1/(1 + log(1 - x*A(x))).
 * @author Sean A. Irvine
 */
public class A052802 extends EgfSequence {

  /** Construct the sequence. */
  public A052802() {
    super(0, "reversion(x*(1+log(1-x)))/x");
  }
}
