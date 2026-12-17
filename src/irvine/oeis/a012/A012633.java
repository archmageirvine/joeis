package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012633 Expansion of e.g.f. sech(arcsinh(x)*arctan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012633 extends EgfSequence {

  /** Construct the sequence. */
  public A012633() {
    super(0, 2, "sech((asinh(x)*atan(x)))");
  }
}
