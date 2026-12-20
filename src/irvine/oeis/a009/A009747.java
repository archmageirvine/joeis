package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009747 E.g.f. tan(x)*sinh(x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009747 extends EgfSequence {

  /** Construct the sequence. */
  public A009747() {
    super(0, 2, "tan(x)*sinh(x)");
  }
}
