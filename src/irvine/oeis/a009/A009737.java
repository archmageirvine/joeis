package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009737 Expansion of e.g.f. tan(x)*exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A009737 extends EgfSequence {

  /** Construct the sequence. */
  public A009737() {
    super(0, "exp(tan(x))*tan(x)");
  }
}
