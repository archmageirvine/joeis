package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009093 Expansion of e.g.f. cos(tanh(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009093 extends EgfSequence {

  /** Construct the sequence. */
  public A009093() {
    super(0, "cos((tanh(x)*log(1+x)))");
  }
}
