package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009078 Expansion of e.g.f. cos(tan(x)*sin(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009078 extends EgfSequence {

  /** Construct the sequence. */
  public A009078() {
    super(0, 2, "cos((tan(x)*sin(x)))");
  }
}
