package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009622 Expansion of sinh(x)*exp(sin(x)).
 * @author Sean A. Irvine
 */
public class A009622 extends EgfSequence {

  /** Construct the sequence. */
  public A009622() {
    super(0, "exp(sin(x))*sinh(x)");
  }
}
