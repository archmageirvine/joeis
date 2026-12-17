package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009576 Expansion of e.g.f. sinh(log(1+x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009576 extends EgfSequence {

  /** Construct the sequence. */
  public A009576() {
    super(0, "sinh(log(1+x))/cos(x)");
  }
}
