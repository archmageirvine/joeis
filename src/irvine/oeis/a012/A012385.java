package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012385 Expansion of e.g.f. sec(tan(x)*arcsin(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012385 extends EgfSequence {

  /** Construct the sequence. */
  public A012385() {
    super(0, 2, "sec((tan(x)*asin(x)))");
  }
}
