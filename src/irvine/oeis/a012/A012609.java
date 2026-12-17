package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012609 Expansion of e.g.f. sech(arcsinh(x)*arcsin(x)) in powers of x^4.
 * @author Sean A. Irvine
 */
public class A012609 extends EgfSequence {

  /** Construct the sequence. */
  public A012609() {
    super(0, 4, "sech((asinh(x)*asin(x)))");
  }
}
