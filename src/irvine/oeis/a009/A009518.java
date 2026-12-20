package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009518 Expansion of e.g.f. sin(tan(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A009518 extends EgfSequence {

  /** Construct the sequence. */
  public A009518() {
    super(0, 2, "sin(tan(x)^2)");
  }
}
