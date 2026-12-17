package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403444 Expansion of Product_{k&gt;=1} (1 - x^k)^10 * E_6(x).
 * @author Sean A. Irvine
 */
public class A403444 extends GfSequence {

  /** Construct the sequence. */
  public A403444() {
    super(0, "A010818(x)*A013973(x)");
  }
}
