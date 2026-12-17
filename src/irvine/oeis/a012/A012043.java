package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012043 Expansion of e.g.f. cosh(sin(arcsinh(x))).
 * @author Sean A. Irvine
 */
public class A012043 extends EgfSequence {

  /** Construct the sequence. */
  public A012043() {
    super(0, 2, "cosh(sin(asinh(x)))");
  }
}
