package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403447 Expansion of Product_{k&gt;=1} (1 - x^k)^16 * E_4(x).
 * @author Sean A. Irvine
 */
public class A403447 extends GfSequence {

  /** Construct the sequence. */
  public A403447() {
    super(0, "A000739(x)*A004009(x)");
  }
}
