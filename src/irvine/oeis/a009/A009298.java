package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009298 Expansion of e.g.f.: exp(x)/cosh(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009298 extends EgfSequence {

  /** Construct the sequence. */
  public A009298() {
    super(0, "exp(x)/cosh(tanh(x))");
  }
}
