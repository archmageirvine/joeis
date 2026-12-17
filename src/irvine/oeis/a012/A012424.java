package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012424 Expansion of e.g.f. cos(arctan(x)*sin(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012424 extends EgfSequence {

  /** Construct the sequence. */
  public A012424() {
    super(0, 2, "cos((atan(x)*sin(x)))");
  }
}
