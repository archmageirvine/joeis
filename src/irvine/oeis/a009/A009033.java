package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009033 Expansion of e.g.f.: cos(log(1+x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009033 extends EgfSequence {

  /** Construct the sequence. */
  public A009033() {
    super(0, "cos((log(1+x)/cosh(x)))");
  }
}
