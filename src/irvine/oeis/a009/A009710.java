package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009710 E.g.f. tan(tan(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A009710 extends EgfSequence {

  /** Construct the sequence. */
  public A009710() {
    super(0, 2, "tan(tan(x)^2)");
  }
}
