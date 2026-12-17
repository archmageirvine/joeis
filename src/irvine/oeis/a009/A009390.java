package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009390 Expansion of e.g.f.: log(1 + tanh(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009390 extends EgfSequence {

  /** Construct the sequence. */
  public A009390() {
    super(0, "log1p(tanh(x))*exp(x)");
  }
}
