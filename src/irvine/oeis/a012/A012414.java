package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012414 Expansion of e.g.f. arcsinh(arctan(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012414 extends EgfSequence {

  /** Construct the sequence. */
  public A012414() {
    super(0, "asinh((atan(x)*exp(x)))");
  }
}
