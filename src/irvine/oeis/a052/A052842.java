package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052842 E.g.f. A(x) = series reversion of (1-x)*(1-exp(-x)).
 * @author Sean A. Irvine
 */
public class A052842 extends EgfSequence {

  /** Construct the sequence. */
  public A052842() {
    super(0, "reversion((1-x)*(1-exp(-x)))");
  }
}
