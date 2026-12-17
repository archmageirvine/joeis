package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009738 Expansion of e.g.f.: tan(x)*exp(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009738 extends EgfSequence {

  /** Construct the sequence. */
  public A009738() {
    super(0, "exp(tanh(x))*tan(x)");
  }
}
