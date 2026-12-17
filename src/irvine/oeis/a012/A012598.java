package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012598 Expansion of e.g.f. exp(arcsinh(x)*arcsin(x)).
 * @author Sean A. Irvine
 */
public class A012598 extends EgfSequence {

  /** Construct the sequence. */
  public A012598() {
    super(0, 2, "exp((asinh(x)*asin(x)))");
  }
}
