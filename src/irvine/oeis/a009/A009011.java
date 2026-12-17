package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009011 Expansion of e.g.f.: 1/cos(tanh(x)) (even-indexed coefficients only).
 * @author Sean A. Irvine
 */
public class A009011 extends EgfSequence {

  /** Construct the sequence. */
  public A009011() {
    super(0, 2, "1/cos(tanh(x))");
  }
}
