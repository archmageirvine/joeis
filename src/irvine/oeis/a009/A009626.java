package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009626 Expansion of sinh(x)*sin(sin(x)).
 * @author Sean A. Irvine
 */
public class A009626 extends EgfSequence {

  /** Construct the sequence. */
  public A009626() {
    super(0, 2, "sinh(x)*sin(sin(x))");
  }
}
