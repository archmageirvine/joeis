package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009016 Expansion of E.g.f.: cos(cosh(x)*x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009016 extends EgfSequence {

  /** Construct the sequence. */
  public A009016() {
    super(0, 2, "cos((x*cosh(x)))");
  }
}
