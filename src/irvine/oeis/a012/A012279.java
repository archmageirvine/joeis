package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012279 Expansion of e.g.f. sec(exp(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012279 extends EgfSequence {

  /** Construct the sequence. */
  public A012279() {
    super(0, "sec((exp(x)*log(1+x)))");
  }
}
