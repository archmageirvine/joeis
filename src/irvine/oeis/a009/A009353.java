package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009353 Expansion of log(1+sinh(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009353 extends EgfSequence {

  /** Construct the sequence. */
  public A009353() {
    super(0, "log1p(sinh(x))*exp(x)");
  }
}
