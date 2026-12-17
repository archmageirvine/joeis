package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012607 Expansion of e.g.f. cosh(arcsinh(x)*arcsin(x)) in powers of x^4.
 * @author Sean A. Irvine
 */
public class A012607 extends EgfSequence {

  /** Construct the sequence. */
  public A012607() {
    super(0, 4, "cosh((asinh(x)*asin(x)))");
  }
}
