package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013336 Expansion of e.g.f.: arctanh(exp(x)-sec(x)).
 * @author Sean A. Irvine
 */
public class A013336 extends EgfSequence {

  /** Construct the sequence. */
  public A013336() {
    super(0, "atanh((exp(x)-sec(x)))");
  }
}
