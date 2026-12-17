package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009025 Expansion of e.g.f.: cos(log(1+x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009025 extends EgfSequence {

  /** Construct the sequence. */
  public A009025() {
    super(0, "cos(log(1+x))/cos(x)");
  }
}
