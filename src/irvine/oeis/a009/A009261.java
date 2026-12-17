package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009261 E.g.f.: Expansion of exp(tanh(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009261 extends EgfSequence {

  /** Construct the sequence. */
  public A009261() {
    super(0, "exp(tanh(tanh(x)))");
  }
}
