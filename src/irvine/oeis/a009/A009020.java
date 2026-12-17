package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009020 Expansion of e.g.f.: cos(log(1 + sinh(x))).
 * @author Sean A. Irvine
 */
public class A009020 extends EgfSequence {

  /** Construct the sequence. */
  public A009020() {
    super(0, "cos(log(1+sinh(x)))");
  }
}
