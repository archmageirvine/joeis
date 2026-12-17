package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012248 Expansion of e.g.f. exp(arcsinh(arcsin(x))).
 * @author Sean A. Irvine
 */
public class A012248 extends EgfSequence {

  /** Construct the sequence. */
  public A012248() {
    super(0, "exp(asinh(asin(x)))");
  }
}
