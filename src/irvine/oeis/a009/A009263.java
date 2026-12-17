package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009263 Expansion of e.g.f.: exp(tanh(x)).x.
 * @author Sean A. Irvine
 */
public class A009263 extends EgfSequence {

  /** Construct the sequence. */
  public A009263() {
    super(0, "x*exp(tanh(x))");
  }
}
