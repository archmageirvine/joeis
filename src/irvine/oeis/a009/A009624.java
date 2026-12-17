package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009624 Expansion of sinh(x)*exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A009624 extends EgfSequence {

  /** Construct the sequence. */
  public A009624() {
    super(0, "exp(tan(x))*sinh(x)");
  }
}
