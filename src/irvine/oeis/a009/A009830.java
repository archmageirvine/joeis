package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009830 Expansion of tanh(x).exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A009830 extends EgfSequence {

  /** Construct the sequence. */
  public A009830() {
    super(0, "exp(tan(x))*tanh(x)");
  }
}
