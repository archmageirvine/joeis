package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009824 Expansion of e.g.f.: tanh(x)*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009824 extends EgfSequence {

  /** Construct the sequence. */
  public A009824() {
    super(0, "cos(log(1+x))*tanh(x)");
  }
}
