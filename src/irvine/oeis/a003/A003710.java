package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003710 Expansion of e.g.f. cos(tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A003710 extends EgfSequence {

  /** Construct the sequence. */
  public A003710() {
    super(0, 2, "cos(tan(x))");
  }
}
