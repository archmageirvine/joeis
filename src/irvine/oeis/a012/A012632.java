package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012632 Expansion of e.g.f. sec(arcsinh(x)*arctan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012632 extends EgfSequence {

  /** Construct the sequence. */
  public A012632() {
    super(0, 2, "sec((asinh(x)*atan(x)))");
  }
}
