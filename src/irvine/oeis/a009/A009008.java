package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009008 Expansion of e.g.f.: 1/cos(sin(x)) (even-indexed coefficients only).
 * @author Sean A. Irvine
 */
public class A009008 extends EgfSequence {

  /** Construct the sequence. */
  public A009008() {
    super(0, 2, "1/cos(sin(x))");
  }
}
