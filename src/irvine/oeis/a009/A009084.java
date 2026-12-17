package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009084 Expansion of e.g.f.: cos(tanh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009084 extends EgfSequence {

  /** Construct the sequence. */
  public A009084() {
    super(0, "cos(tanh(log(1+x)))");
  }
}
