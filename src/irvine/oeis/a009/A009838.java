package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009838 Expansion of e.g.f.: tanh(x)/(1+x).
 * @author Sean A. Irvine
 */
public class A009838 extends EgfSequence {

  /** Construct the sequence. */
  public A009838() {
    super(0, "tanh(x)/(1+x)");
  }
}
