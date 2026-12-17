package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009371 Expansion of log(1+tan(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009371 extends EgfSequence {

  /** Construct the sequence. */
  public A009371() {
    super(0, "log1p(tan(x))*exp(x)");
  }
}
