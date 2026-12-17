package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403446 Expansion of Product_{k&gt;=1} (1 - x^k)^14 * E_4(x)^2.
 * @author Sean A. Irvine
 */
public class A403446 extends GfSequence {

  /** Construct the sequence. */
  public A403446() {
    super(0, "A010821(x)*A008410(x)");
  }
}
