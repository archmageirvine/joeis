package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009010 Expansion of e.g.f.: 1/cos(tan(x)) (even-indexed coefficients only).
 * @author Sean A. Irvine
 */
public class A009010 extends EgfSequence {

  /** Construct the sequence. */
  public A009010() {
    super(0, 2, "1/cos(tan(x))");
  }
}
