package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009625 Expansion of sinh(x)*exp(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009625 extends EgfSequence {

  /** Construct the sequence. */
  public A009625() {
    super(0, "exp(tanh(x))*sinh(x)");
  }
}
