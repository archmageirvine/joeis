package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009269 Expansion of e.g.f. exp(tanh(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009269 extends EgfSequence {

  /** Construct the sequence. */
  public A009269() {
    super(0, "exp((tanh(x)*log(1+x)))");
  }
}
