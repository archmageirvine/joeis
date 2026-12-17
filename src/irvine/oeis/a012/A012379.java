package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012379 Expansion of e.g.f. cos(tan(x)*arcsin(x))  (even powers only).
 * @author Sean A. Irvine
 */
public class A012379 extends EgfSequence {

  /** Construct the sequence. */
  public A012379() {
    super(0, 2, "cos((tan(x)*asin(x)))");
  }
}
