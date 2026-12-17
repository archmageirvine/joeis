package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012361 Expansion of e.g.f. arcsin(tan(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012361 extends EgfSequence {

  /** Construct the sequence. */
  public A012361() {
    super(0, "asin((tan(x)*exp(x)))");
  }
}
