package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009165 Expansion of e.g.f. cosh(tan(x)*sinh(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A009165 extends EgfSequence {

  /** Construct the sequence. */
  public A009165() {
    super(0, 2, "cosh((tan(x)*sinh(x)))");
  }
}
