package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009778 Expansion of e.g.f.: tanh(log(1+x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009778 extends EgfSequence {

  /** Construct the sequence. */
  public A009778() {
    super(0, "tanh(log(1+x))*exp(x)");
  }
}
