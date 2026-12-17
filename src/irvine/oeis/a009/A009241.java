package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009241 Expansion of e.g.f.: exp(tan(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009241 extends EgfSequence {

  /** Construct the sequence. */
  public A009241() {
    super(0, "exp(tan(tanh(x)))");
  }
}
