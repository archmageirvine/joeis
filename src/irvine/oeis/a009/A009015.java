package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009015 Expansion of e.g.f.: cos(x*cos(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009015 extends EgfSequence {

  /** Construct the sequence. */
  public A009015() {
    super(0, 2, "cos((x*cos(x)))");
  }
}
