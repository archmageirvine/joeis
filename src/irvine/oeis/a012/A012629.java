package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012629 Expansion of e.g.f. tanh(arcsinh(x)*arctan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012629 extends EgfSequence {

  /** Construct the sequence. */
  public A012629() {
    super(0, 2, "tanh((asinh(x)*atan(x)))");
  }
}
