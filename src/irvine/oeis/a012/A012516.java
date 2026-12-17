package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012516 Expansion of e.g.f. arctanh(sinh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012516 extends EgfSequence {

  /** Construct the sequence. */
  public A012516() {
    super(0, "atanh((sinh(x)*log(1+x)))");
  }
}
