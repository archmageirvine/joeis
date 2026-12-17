package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012821 Expansion of e.g.f. exp(sec(x)*arcsinh(x)).
 * @author Sean A. Irvine
 */
public class A012821 extends EgfSequence {

  /** Construct the sequence. */
  public A012821() {
    super(0, "exp((sec(x)*asinh(x)))");
  }
}
