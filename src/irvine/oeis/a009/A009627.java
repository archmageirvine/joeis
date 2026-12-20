package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009627 Expansion of sinh(x)*sin(tan(x)).
 * @author Sean A. Irvine
 */
public class A009627 extends EgfSequence {

  /** Construct the sequence. */
  public A009627() {
    super(0, 2, "sinh(x)*sin(tan(x))");
  }
}
