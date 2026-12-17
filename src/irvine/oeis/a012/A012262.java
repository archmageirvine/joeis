package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012262 Expansion of e.g.f. exp(arctanh(arcsinh(x))).
 * @author Sean A. Irvine
 */
public class A012262 extends EgfSequence {

  /** Construct the sequence. */
  public A012262() {
    super(0, "exp(atanh(asinh(x)))");
  }
}
