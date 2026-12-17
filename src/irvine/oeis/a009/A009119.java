package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009119 Expansion of e.g.f. cos(x/cosh(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009119 extends EgfSequence {

  /** Construct the sequence. */
  public A009119() {
    super(0, 2, "cos((x/cosh(x)))");
  }
}
