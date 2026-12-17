package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012358 Expansion of e.g.f. arctanh(tan(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012358 extends EgfSequence {

  /** Construct the sequence. */
  public A012358() {
    super(0, "atanh((tan(x)*log(1+x)))");
  }
}
