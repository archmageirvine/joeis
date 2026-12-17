package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009050 Expansion of e.g.f. cos(x*sin(x)) (even power only).
 * @author Sean A. Irvine
 */
public class A009050 extends EgfSequence {

  /** Construct the sequence. */
  public A009050() {
    super(0, 2, "cos((x*sin(x)))");
  }
}
