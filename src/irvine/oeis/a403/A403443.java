package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403443 Expansion of Product_{k&gt;=1} (1 - x^k)^10 * E_4(x) * E_6(x).
 * @author Sean A. Irvine
 */
public class A403443 extends GfSequence {

  /** Construct the sequence. */
  public A403443() {
    super(0, "A010818(x)*A013974(x)");
  }
}
