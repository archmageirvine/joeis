package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012115 Expansion of e.g.f. of cos(arcsin(arcsinh(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A012115 extends EgfSequence {

  /** Construct the sequence. */
  public A012115() {
    super(0, 2, "cos(asin(asinh(x)))");
  }
}
