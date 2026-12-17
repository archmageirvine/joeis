package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009035 Expansion of e.g.f.: cos(log(1+x)^2).
 * @author Sean A. Irvine
 */
public class A009035 extends EgfSequence {

  /** Construct the sequence. */
  public A009035() {
    super(0, "cos((log(1+x)^2))");
  }
}
