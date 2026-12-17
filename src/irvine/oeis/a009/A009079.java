package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009079 Expansion of e.g.f. cos(tan(x)*sinh(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009079 extends EgfSequence {

  /** Construct the sequence. */
  public A009079() {
    super(0, 2, "cos((tan(x)*sinh(x)))");
  }
}
