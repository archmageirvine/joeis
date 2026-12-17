package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009083 Expansion of e.g.f. cos(tan(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A009083 extends EgfSequence {

  /** Construct the sequence. */
  public A009083() {
    super(0, 2, "cos((tan(x)^2))");
  }
}
