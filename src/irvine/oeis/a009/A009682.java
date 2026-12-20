package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009682 Expansion of tan(sinh(x))*sin(x).
 * @author Sean A. Irvine
 */
public class A009682 extends EgfSequence {

  /** Construct the sequence. */
  public A009682() {
    super(0, 2, "tan(sinh(x))*sin(x)");
  }
}
