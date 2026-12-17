package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009264 Expansion of e.g.f.: exp(tanh(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009264 extends EgfSequence {

  /** Construct the sequence. */
  public A009264() {
    super(0, "exp(tanh(x))/cos(x)");
  }
}
