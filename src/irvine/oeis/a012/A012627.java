package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012627 Expansion of e.g.f. cos(arcsinh(x)*arctan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012627 extends EgfSequence {

  /** Construct the sequence. */
  public A012627() {
    super(0, 2, "cos((asinh(x)*atan(x)))");
  }
}
