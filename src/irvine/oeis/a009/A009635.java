package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009635 Expansion of e.g.f. tan(x*exp(x)).
 * @author Sean A. Irvine
 */
public class A009635 extends EgfSequence {

  /** Construct the sequence. */
  public A009635() {
    super(0, "tan(x*exp(x))");
  }
}
