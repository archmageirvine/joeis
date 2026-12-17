package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009828 Expansion of tanh(x)*exp(sin(x)).
 * @author Sean A. Irvine
 */
public class A009828 extends EgfSequence {

  /** Construct the sequence. */
  public A009828() {
    super(0, "exp(sin(x))*tanh(x)");
  }
}
