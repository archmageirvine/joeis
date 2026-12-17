package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012384 Expansion of e.g.f. cosh(tan(x)*arcsin(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012384 extends EgfSequence {

  /** Construct the sequence. */
  public A012384() {
    super(0, 2, "cosh((tan(x)*asin(x)))");
  }
}
