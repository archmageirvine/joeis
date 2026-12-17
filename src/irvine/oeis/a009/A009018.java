package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009018 Expansion of e.g.f.: cos(log(1+log(1+x))).
 * @author Sean A. Irvine
 */
public class A009018 extends EgfSequence {

  /** Construct the sequence. */
  public A009018() {
    super(0, "cos(log(1+log(1+x)))");
  }
}
