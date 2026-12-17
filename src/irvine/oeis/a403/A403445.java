package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403445 Expansion of Product_{k&gt;=1} (1 - x^k)^14 * E_4(x).
 * @author Sean A. Irvine
 */
public class A403445 extends GfSequence {

  /** Construct the sequence. */
  public A403445() {
    super(0, "A010821(x)*A004009(x)");
  }
}
