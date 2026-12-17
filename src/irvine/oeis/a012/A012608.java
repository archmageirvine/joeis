package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012608 Expansion of e.g.f. sec(arcsinh(x)*arcsin(x)), powers of x^4 only.
 * @author Sean A. Irvine
 */
public class A012608 extends EgfSequence {

  /** Construct the sequence. */
  public A012608() {
    super(0, 4, "sec((asinh(x)*asin(x)))");
  }
}
