package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009613 Expansion of e.g.f. sinh(tan(x)*tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009613 extends EgfSequence {

  /** Construct the sequence. */
  public A009613() {
    super(0, 2, "sinh(tan(x)*tan(x))");
  }
}
