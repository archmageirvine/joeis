package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009392 Expansion of e.g.f.: log(1+tanh(x))/cosh(x).
 * @author Sean A. Irvine
 */
public class A009392 extends EgfSequence {

  /** Construct the sequence. */
  public A009392() {
    super(0, "log(1+tanh(x))/cosh(x)");
  }
}
