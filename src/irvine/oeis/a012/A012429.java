package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012429 Expansion of e.g.f. cosh(arctan(x)*sin(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012429 extends EgfSequence {

  /** Construct the sequence. */
  public A012429() {
    super(0, 2, "cosh((atan(x)*sin(x)))");
  }
}
