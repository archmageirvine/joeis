package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009810 Expansion of e.g.f.: tanh(tan(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009810 extends EgfSequence {

  /** Construct the sequence. */
  public A009810() {
    super(0, "tanh(tan(x))*exp(x)");
  }
}
