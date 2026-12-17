package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009062 Expansion of e.g.f.: cos(sinh(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009062 extends EgfSequence {

  /** Construct the sequence. */
  public A009062() {
    super(0, "cos((sinh(x)*log(1+x)))");
  }
}
