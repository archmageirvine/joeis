package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009009 Expansion of e.g.f.: 1/cos(sinh(x)) (even-indexed coefficients only).
 * @author Sean A. Irvine
 */
public class A009009 extends EgfSequence {

  /** Construct the sequence. */
  public A009009() {
    super(0, 2, "1/cos(sinh(x))");
  }
}
