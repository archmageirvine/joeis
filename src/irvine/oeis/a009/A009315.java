package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009315 Expansion of log(1+log(1+x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009315 extends EgfSequence {

  /** Construct the sequence. */
  public A009315() {
    super(0, "log1p(log(1+x))*exp(x)");
  }
}
