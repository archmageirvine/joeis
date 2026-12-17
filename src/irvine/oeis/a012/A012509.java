package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012509 Expansion of e.g.f. -log(cos(x)*cos(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012509 extends EgfSequence {

  /** Construct the sequence. */
  public A012509() {
    super(0, 2, "-log((cos(x)^2))");
  }
}
