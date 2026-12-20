package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009740 Expansion of tan(x)*sin(sin(x)).
 * @author Sean A. Irvine
 */
public class A009740 extends EgfSequence {

  /** Construct the sequence. */
  public A009740() {
    super(0, 2, "tan(x)*sin(sin(x))");
  }
}
