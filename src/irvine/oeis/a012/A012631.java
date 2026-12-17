package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012631 Expansion of e.g.f. cosh(arcsinh(x)*arctan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012631 extends EgfSequence {

  /** Construct the sequence. */
  public A012631() {
    super(0, 2, "cosh((asinh(x)*atan(x)))");
  }
}
