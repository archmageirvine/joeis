package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009038 Expansion of E.g.f. cos(sin(sinh(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A009038 extends EgfSequence {

  /** Construct the sequence. */
  public A009038() {
    super(0, 2, "cos(sin(sinh(x)))");
  }
}
