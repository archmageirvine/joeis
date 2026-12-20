package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009548 Expansion of e.g.f. sin(x)*sin(tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009548 extends EgfSequence {

  /** Construct the sequence. */
  public A009548() {
    super(0, 2, "sin(x)*sin(tan(x))");
  }
}
