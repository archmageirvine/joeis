package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012622 Expansion of e.g.f. exp(arcsinh(x)*arctan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012622 extends EgfSequence {

  /** Construct the sequence. */
  public A012622() {
    super(0, 2, "exp((asinh(x)*atan(x)))");
  }
}
