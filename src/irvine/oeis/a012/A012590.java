package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012590 Expansion of e.g.f. arcsinh(arcsinh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012590 extends EgfSequence {

  /** Construct the sequence. */
  public A012590() {
    super(0, "asinh((asinh(x)*exp(x)))");
  }
}
