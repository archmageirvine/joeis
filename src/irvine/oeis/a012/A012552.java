package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012552 Expansion of e.g.f. sec(sinh(x)*tan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012552 extends EgfSequence {

  /** Construct the sequence. */
  public A012552() {
    super(0, 2, "sec((sinh(x)*tan(x)))");
  }
}
