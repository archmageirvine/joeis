package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009274 E.g.f.: exp(tanh(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009274 extends EgfSequence {

  /** Construct the sequence. */
  public A009274() {
    super(0, "exp((tanh(x)/cos(x)))");
  }
}
