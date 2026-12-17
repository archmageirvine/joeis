package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403442 Expansion of Product_{k&gt;=1} (1 - x^k)^8 * E_6(x).
 * @author Sean A. Irvine
 */
public class A403442 extends GfSequence {

  /** Construct the sequence. */
  public A403442() {
    super(0, "A000731(x)*A013973(x)");
  }
}
