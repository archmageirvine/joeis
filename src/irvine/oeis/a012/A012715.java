package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012715 Expansion of e.g.f. sinh(arctanh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012715 extends EgfSequence {

  /** Construct the sequence. */
  public A012715() {
    super(0, "sinh((atanh(x)*exp(x)))");
  }
}
