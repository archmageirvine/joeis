package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009524 Expansion of e.g.f.: sin(tanh(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009524 extends EgfSequence {

  /** Construct the sequence. */
  public A009524() {
    super(0, "sin(tanh(x))*exp(x)");
  }
}
