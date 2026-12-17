package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012610 Expansion of e.g.f. exp(arcsinh(x)*tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012610 extends EgfSequence {

  /** Construct the sequence. */
  public A012610() {
    super(0, 2, "exp((asinh(x)*tan(x)))");
  }
}
