package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009354 Expansion of e.g.f. log(1+sinh(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009354 extends EgfSequence {

  /** Construct the sequence. */
  public A009354() {
    super(0, "log(1+sinh(x))/cos(x)");
  }
}
