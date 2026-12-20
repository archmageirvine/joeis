package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009741 Expansion of tan(x)*sin(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009741 extends EgfSequence {

  /** Construct the sequence. */
  public A009741() {
    super(0, 2, "tan(x)*sin(sinh(x))");
  }
}
