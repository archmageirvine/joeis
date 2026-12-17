package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009615 Expansion of e.g.f.: sinh(tanh(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009615 extends EgfSequence {

  /** Construct the sequence. */
  public A009615() {
    super(0, "sinh(tanh(x))*exp(x)");
  }
}
